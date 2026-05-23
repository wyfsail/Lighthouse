package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.utils.ZhipuAiUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhipu.oapi.service.v4.model.ChatMessage;
import com.zhipu.oapi.service.v4.model.ChatMessageRole;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 心理测试控制器
 */
@RestController
@RequestMapping("/app/psych-test")
@Tag(name = "APP-心理测试")
@RequiredArgsConstructor
@Slf4j
public class PsychTestController {

    private final ZhipuAiUtils zhipuAiUtils;
    private final ObjectMapper objectMapper;

    /**
     * 分析心理测试结果
     */
    @PostMapping("/analyze")
    @Operation(summary = "分析心理测试结果")
    @SaCheckLogin
    public SaResult analyze(@RequestBody Map<String, Object> params) {
        try {
            String testName = (String) params.get("testName");
            @SuppressWarnings("unchecked")
            List<Map<String, String>> qaList = (List<Map<String, String>>) params.get("qaList");

            if (testName == null || qaList == null || qaList.isEmpty()) {
                return SaResult.error("测试数据不完整");
            }

            // 构建测试内容
            StringBuilder testContent = new StringBuilder();
            testContent.append("测试名称: ").append(testName).append("\n\n");
            testContent.append("问题和回答:\n");
            for (int i = 0; i < qaList.size(); i++) {
                Map<String, String> qa = qaList.get(i);
                testContent.append(i + 1).append(". ").append(qa.get("question")).append("\n");
                testContent.append("   回答: ").append(qa.get("answer")).append("\n\n");
            }

            // 调用AI生成分析报告
            List<ChatMessage> messages = new ArrayList<>();
            messages.add(new ChatMessage(ChatMessageRole.SYSTEM.value(),
                    "你是一位专业的心理咨询师。用户完成了一个心理测试，请根据他们的回答给出专业、温暖、有建设性的分析报告。" +
                            "\n\n报告格式要求（使用Markdown格式）：" +
                            "\n### 测试结果分析" +
                            "\n根据你的回答，可以看出..." +
                            "\n\n### 心理状态评估" +
                            "\n当前你的心理状态..." +
                            "\n\n### 建议与改善方向" +
                            "\n1. 建议一..." +
                            "\n2. 建议二..." +
                            "\n\n### 温馨提示" +
                            "\n最后的鼓励和提醒..." +
                            "\n\n报告要求：专业、温暖、具体、可操作，字数300-500字。"));
            messages.add(new ChatMessage(ChatMessageRole.USER.value(), testContent.toString()));

            String analysis = zhipuAiUtils.chatPsychologist(messages);

            // 异步更新用户画像
            updateUserProfile(testName, qaList, analysis);

            return SaResult.ok().setData(analysis);
        } catch (Exception e) {
            log.error("心理测试分析失败", e);
            return SaResult.error("分析失败，请稍后重试");
        }
    }

    /**
     * 更新用户心理画像
     */
    private void updateUserProfile(String testName, List<Map<String, String>> qaList, String analysis) {
        try {
            String userId = StpUtil.getLoginIdAsString();
            
            // 这里可以保存到用户画像表或扩展字段中
            // 目前简化处理，记录到日志
            Map<String, Object> profileData = new HashMap<>();
            profileData.put("userId", userId);
            profileData.put("testName", testName);
            profileData.put("testDate", System.currentTimeMillis());
            profileData.put("questionCount", qaList.size());
            
            // 提取关键词作为标签
            List<String> tags = extractTags(analysis);
            profileData.put("tags", tags);
            
            log.info("用户心理画像更新: {}", objectMapper.writeValueAsString(profileData));
            
            // TODO: 保存到数据库的用户画像表
            // userProfileService.save(profileData);
            
        } catch (Exception e) {
            log.error("更新用户画像失败", e);
        }
    }

    /**
     * 从分析报告中提取关键标签
     */
    private List<String> extractTags(String analysis) {
        List<String> tags = new ArrayList<>();
        
        // 简单的关键词匹配
        String lowerAnalysis = analysis.toLowerCase();
        
        if (lowerAnalysis.contains("焦虑") || lowerAnalysis.contains("紧张")) {
            tags.add("焦虑倾向");
        }
        if (lowerAnalysis.contains("压力") || lowerAnalysis.contains("疲惫")) {
            tags.add("压力较大");
        }
        if (lowerAnalysis.contains("积极") || lowerAnalysis.contains("乐观")) {
            tags.add("心态积极");
        }
        if (lowerAnalysis.contains("社交") || lowerAnalysis.contains("人际")) {
            tags.add("社交关注");
        }
        if (lowerAnalysis.contains("情绪") || lowerAnalysis.contains("心情")) {
            tags.add("情绪管理");
        }
        
        return tags;
    }

    /**
     * 获取用户的心理画像
     */
    @GetMapping("/profile")
    @Operation(summary = "获取用户心理画像")
    @SaCheckLogin
    public SaResult getProfile() {
        try {
            String userId = StpUtil.getLoginIdAsString();
            
            // TODO: 从数据库查询用户画像
            // UserProfile profile = userProfileService.getByUserId(userId);
            
            // 目前返回模拟数据
            Map<String, Object> profile = new HashMap<>();
            profile.put("userId", userId);
            
            List<String> tags = new ArrayList<>();
            tags.add("心态积极");
            tags.add("压力较大");
            tags.add("情绪管理");
            profile.put("tags", tags);
            
            profile.put("testCount", 3);
            profile.put("lastTestDate", System.currentTimeMillis());
            
            return SaResult.ok().setData(profile);
        } catch (Exception e) {
            log.error("获取用户画像失败", e);
            return SaResult.error("获取失败");
        }
    }
}

