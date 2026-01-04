package cn.tecgui.bigdata.controller.ai;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.entity.vo.app.PagePublicVo;
import cn.tecgui.bigdata.domain.app.AppPsychTestRecord;
import cn.tecgui.bigdata.service.app.AppPagesService;
import cn.tecgui.bigdata.service.app.AppPsychTestRecordService;
import cn.tecgui.bigdata.utils.ZhipuAiUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhipu.oapi.service.v4.model.ChatMessage;
import com.zhipu.oapi.service.v4.model.ChatMessageRole;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import cn.tecgui.bigdata.entity.bo.*;
import cn.tecgui.bigdata.utils.CozeClients;
import cn.tecgui.bigdata.utils.DouBaoClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import javax.annotation.Resource;
import java.util.*;

@RestController
@RequestMapping("/ai/data")
@Tag(name = "AI - 模型接口")
public class DataController {

    @Value("${flask.url}")
    private String flaskUrl;

    private final RestTemplate restTemplate;

    private final CozeClients cozeClients;

    private final DouBaoClient douBaoClient;
    
    @Resource
    private ZhipuAiUtils zhipuAiUtils;
    
    @Resource
    private AppPagesService appPagesService;

    @Resource
    private AppPsychTestRecordService appPsychTestRecordService;


    private static final Map<String, List<DouBaoMessageBO>> HistoryList=new LinkedHashMap<>();

    public DataController(RestTemplate restTemplate, CozeClients cozeClients, DouBaoClient douBaoClient) {
        this.restTemplate = restTemplate;
        this.cozeClients = cozeClients;
        this.douBaoClient = douBaoClient;
    }

    @Operation(summary = "用户画像")
    @GetMapping("/user")
    public SaResult getData() {
        try {
            // 获取用户最近的帖子内容
            List<PagePublicVo> pages = appPagesService.selectMyPageList(StpUtil.getLoginIdAsLong());
            
            // 构建用户行为文本
            StringBuilder userBehavior = new StringBuilder("用户的最近动态：\n");
            int limit = Math.min(pages.size(), 10);
            for (int i = 0; i < limit; i++) {
                userBehavior.append(i + 1).append(". ").append(pages.get(i).getContent()).append("\n");
            }
            if (limit == 0) {
                userBehavior.append("用户暂无动态。");
            }

            // 获取最新心理测试记录
            QueryWrapper<AppPsychTestRecord> testWrapper = new QueryWrapper<>();
            testWrapper.eq("uid", StpUtil.getLoginIdAsLong());
            testWrapper.orderByDesc("create_time");
            testWrapper.last("LIMIT 1");
            AppPsychTestRecord testRecord = appPsychTestRecordService.getOne(testWrapper);

            if (testRecord != null) {
                userBehavior.append("\n\n【心理测试记录】\n");
                userBehavior.append("测试名称：").append(testRecord.getTestName()).append("\n");
                userBehavior.append("分析结果：").append(testRecord.getResult()).append("\n");
            }

            // 构建 Prompt
            String prompt = "请根据以下用户的最近动态和心理测试记录，分析用户画像。\n" +
                    userBehavior.toString() + "\n" +
                    "请严格按照以下 JSON 格式返回，不要包含 markdown 标记：\n" +
                    "{\n" +
                    "  \"keywords\": [\"关键词1\", \"关键词2\", \"关键词3\", \"关键词4\", \"关键词5\"], \n" +
                    "  \"personal\": \"活跃时段推测（例如：深夜活跃、工作日摸鱼等）\", \n" +
                    "  \"nature\": [\"性格标签1\", \"性格标签2\", \"性格标签3\"]\n" +
                    "}";

            // 调用智谱 AI
            List<ChatMessage> messages = new ArrayList<>();
            messages.add(new ChatMessage(ChatMessageRole.USER.value(), prompt));
            String aiResponse = zhipuAiUtils.chat(messages);
            
            // 清理可能的 Markdown 标记
            aiResponse = aiResponse.replace("```json", "").replace("```", "").trim();

            // 解析 JSON
            JSONObject json = JSONUtil.parseObj(aiResponse);
            
            UserTagBO result = new UserTagBO();
            result.setKeywords(json.getBeanList("keywords", String.class));
            result.setPersonal(json.getStr("personal"));
            result.setNature(json.getBeanList("nature", String.class));
            
            return SaResult.ok().setData(result);

        } catch (Exception e) {
            e.printStackTrace();
            // 返回模拟数据，防止前端报错
            UserTagBO mockData = new UserTagBO();
            mockData.setPersonal("暂无画像数据 (数据不足)");
            mockData.setKeywords(Arrays.asList("潜水", "观察"));
            mockData.setNature(Arrays.asList("神秘", "低调"));
            return SaResult.ok().setData(mockData);
        }
    }

    @Operation(summary = "霸凌预测")
    @GetMapping("/bullying")
    public SaResult bullying() {
        try {
            // 获取用户最近的帖子内容
            List<PagePublicVo> pages = appPagesService.selectMyPageList(StpUtil.getLoginIdAsLong());
            
            StringBuilder userBehavior = new StringBuilder();
            int limit = Math.min(pages.size(), 10);
            for (int i = 0; i < limit; i++) {
                userBehavior.append(pages.get(i).getContent()).append("\n");
            }
            if (userBehavior.length() == 0) {
                userBehavior.append("暂无内容");
            }

            // 构建 Prompt
            String prompt = "请分析以下用户的发帖内容，判断其是否可能正在遭受网络霸凌，或者有被霸凌的风险（例如表现出极度消极、求助、被辱骂等）。\n" +
                    "内容：\n" + userBehavior.toString() + "\n" +
                    "请严格按照以下 JSON 格式返回，不要包含 markdown 标记：\n" +
                    "{\n" +
                    "  \"bullyingPredicted\": true/false \n" +
                    "}";

            // 调用智谱 AI
            List<ChatMessage> messages = new ArrayList<>();
            messages.add(new ChatMessage(ChatMessageRole.USER.value(), prompt));
            String aiResponse = zhipuAiUtils.chat(messages);
            
            // 清理
            aiResponse = aiResponse.replace("```json", "").replace("```", "").trim();
            
            JSONObject json = JSONUtil.parseObj(aiResponse);
            
            UserBullyingBO result = new UserBullyingBO();
            result.setUid(StpUtil.getLoginIdAsString());
            result.setBullyingPredicted(json.getBool("bullyingPredicted", false));
            
            return SaResult.ok().setData(result);
        } catch (Exception e) {
            // 返回模拟数据
            UserBullyingBO mockData = new UserBullyingBO();
            mockData.setUid(StpUtil.getLoginIdAsString());
            mockData.setBullyingPredicted(false);
            return SaResult.ok().setData(mockData);
        }
    }

    @Operation(summary = "心理咨询")
    @GetMapping("/psychologist")
    public SaResult psychologist(String content) {
        try {
            // 获取历史记录 (简单的内存实现，生产环境应存数据库)
            String uid = StpUtil.getLoginIdAsString();
            // 这里为了演示，暂时只处理单轮或简单上下文，或者我们可以复用之前的 HistoryList 逻辑
            
            List<ChatMessage> messages = new ArrayList<>();
            // System Prompt
            messages.add(new ChatMessage(ChatMessageRole.SYSTEM.value(), "你是一位经验丰富、富有同理心的心理咨询专家。你的名字叫“心语”。请用温暖、专业、治愈的语气与用户交流，帮助他们排解压力，解答心理困惑。"));
            messages.add(new ChatMessage(ChatMessageRole.USER.value(), content));
            
            String response = zhipuAiUtils.chatPsychologist(messages);
            return SaResult.ok().setData(response);
        } catch (Exception e) {
            e.printStackTrace();
            return SaResult.ok().setData("抱歉，我现在状态不好，请稍后再试。");
        }
    }

    @SaIgnore
    @GetMapping("/doubao")
    public SaResult doubao(String content) {
        DouBaoRequestBO request=new DouBaoRequestBO();
        request.setModel("ep-20241213210416-jdf48");
        request.setStream(false);
        DouBaoMessageBO messageBO=new DouBaoMessageBO("user", content);
        putHistory(StpUtil.getLoginIdAsString(),messageBO);
        request.putMessage(messageBO);
        DouBaoResponse result=douBaoClient.getDouBaoResponse(request);
        DouBaoMessageBO res=result.getMessage();
        putHistory(StpUtil.getLoginIdAsString(),res);
        return SaResult.ok().setData(res);
    }

    private void putHistory(String key, DouBaoMessageBO data) {
        if(HistoryList.containsKey(key)){
            HistoryList.get(key).add(data);
        }else{
            HistoryList.put(key, new ArrayList<>());
            HistoryList.get(key).add(data);
        }
    }
}
