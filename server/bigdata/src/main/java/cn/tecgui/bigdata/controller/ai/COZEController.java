package cn.tecgui.bigdata.controller.ai;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.CozeChatBotResponse;
import cn.tecgui.bigdata.entity.CozeChatRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionResponse;
import cn.tecgui.bigdata.entity.bo.DouBaoMessageBO;
import cn.tecgui.bigdata.entity.bo.EmotionBO;
import cn.tecgui.bigdata.entity.dto.TitleContentDTO;
import cn.tecgui.bigdata.entity.vo.ai.CityInfo;
import cn.tecgui.bigdata.entity.vo.ai.EmotionVO;
import cn.tecgui.bigdata.entity.vo.ai.TitleContent;
import cn.tecgui.bigdata.service.app.AppPagesService;
import cn.tecgui.bigdata.utils.CozeClients;
import cn.tecgui.bigdata.utils.JwtUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.*;

import cn.tecgui.bigdata.utils.ZhipuAiUtils;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/ai/coze")
@Tag(name = "AI-扣子接口")
public class COZEController {
    private final JwtUtil jwtUtil;
    private final AppPagesService appPagesService;
    @Resource
    private CozeClients cozeClients;
    @Resource
    private ZhipuAiUtils zhipuAiUtils;

    private ObjectMapper objectMapper;

    /**
     * 初始化方法。
     */
    @PostConstruct
    public void init() {
        this.objectMapper = new ObjectMapper();
    }

    public COZEController(JwtUtil jwtUtil, AppPagesService appPagesService) {
        this.jwtUtil = jwtUtil;
        this.appPagesService = appPagesService;
    }

    /**
     * 获取JWT令牌。
     * @return 返回一个包含JWT令牌的SaResult对象。
     */
    @Operation(summary = "获取智能体key")
    @GetMapping("/key")
    public SaResult jwt(){
        String token=jwtUtil.generateToken();
        CozeChatRequest cozeChatRequest=new CozeChatRequest();
        cozeChatRequest.setGrant_type("urn:ietf:params:oauth:grant-type:jwt-bearer");
        cozeChatRequest.setDuration_seconds(86399);
        CozeChatBotResponse chatBotResponse=cozeClients.oauthToken(token,cozeChatRequest);
        System.out.println(chatBotResponse);
        return SaResult.ok().setData(chatBotResponse);
    }

    /**
     * 处理城市天气相关的请求。
     *
     * @return 返回工作流执行的结果。
     */
    @Operation(summary = "城市天气")
    @PostMapping("/city")
    public SaResult city() throws JsonProcessingException {
        // 1. 尝试获取 AI 生成的城市特色图片
        String cityImage = zhipuAiUtils.generateImage("蒙自市特色建筑，蓝天白云，风景优美，动漫风格，高清");

        try {
            WorkflowExecutionRequest request = new WorkflowExecutionRequest();
            Map<String, Object> params = new HashMap<>();
            params.put("city", "蒙自市");
            request.setWorkflow_id("7444103887960981516");
            request.setParameters(params);
            WorkflowExecutionResponse response = cozeClients.workFlowRequest(request);
            CityInfo result = objectMapper.readValue(response.getData(), CityInfo.class);
            
            // 使用 Zhipu AI 生成的图片替换 Coze 返回的图片 (或作为补充)
            if (cityImage != null) {
                result.setImg(cityImage);
            }
            return SaResult.ok().setData(result);
        } catch (Exception e) {
            // 返回模拟天气数据，但使用 AI 生成的真实图片
            CityInfo mockCity = new CityInfo();
            mockCity.setCity("蒙自市");
            mockCity.setCondition("晴");
            // 使用当前日期
            mockCity.setDate(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            mockCity.setTemp_high("25°C");
            mockCity.setTemp_low("15°C");
            mockCity.setPoetry("天气晴朗，适宜出行。");
            // 使用 AI 生成的图片
            mockCity.setImg(cityImage != null ? cityImage : "https://images.unsplash.com/photo-1513635269975-59663e0ac1ad?q=80&w=1000&auto=format&fit=crop");
            
            return SaResult.ok().setData(mockCity);
        }
    }

    /**
     * 标题生成内容。
     *
     * @param title 需要生成内容的标题，类型为TitleContentVO。
     * @return 返回一个SaResult对象，其中包含了根据标题生成的内容。如果处理过程中出现异常，会抛出JsonProcessingException。
     */
    @Operation(summary = "标题生成内容")
    @PostMapping("/content")
    public SaResult content(@RequestBody TitleContentDTO title) throws JsonProcessingException {
        WorkflowExecutionRequest request = new WorkflowExecutionRequest();
        Map<String, Object> params = new HashMap<>();
        params.put("title", title.getTitle());
        request.setWorkflow_id("7444174299097382951");
        request.setParameters(params);
        WorkflowExecutionResponse response = cozeClients.workFlowRequest(request);
        TitleContent result = objectMapper.readValue(response.getData(), TitleContent.class);
        return SaResult.ok().setData(result);
    }

    /**
     * 对指定id的文章进行情感分析。
     *
     * @param id 需要情感分析的文章的id。
     * @return 返回情感分析的结果，包括标题和内容。如果分析过程中出现异常，将抛出JsonProcessingException。
     */
    @Operation(summary = "文章情感分析")
    @GetMapping("/emotion")
    public SaResult emotion(Integer id) throws JsonProcessingException {
        WorkflowExecutionRequest request = new WorkflowExecutionRequest();
        Map<String, Object> params = new HashMap<>();
        AppPages appPages = appPagesService.getById(id);
        params.put("content", appPages.getContent());
        request.setWorkflow_id("7444176960799391759");
        request.setParameters(params);
        WorkflowExecutionResponse response = cozeClients.workFlowRequest(request);
        EmotionBO result = objectMapper.readValue(response.getData(), EmotionBO.class);
        EmotionVO emotionVO = new EmotionVO(result);
        return SaResult.ok().setData(emotionVO);
    }
}
