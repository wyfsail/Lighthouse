package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.util.StrUtil;
import cn.tecgui.bigdata.utils.ZhipuAiUtils;
import com.zhipu.oapi.service.v4.model.ChatMessage;
import com.zhipu.oapi.service.v4.model.ChatMessageRole;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Arrays;
import java.util.List;

/**
 * 移动端陪伴聊天（数字人/自定义人格）接口。
 * 前端入口：/m/page/chat 与 /m/page/relax/chat。
 */
@RestController
@RequestMapping("/app/ai/companion")
@CrossOrigin(origins = "*")
@Tag(name = "AI - 陪伴聊天")
@RequiredArgsConstructor
@Slf4j
public class AiCompanionController {

    private final ZhipuAiUtils zhipuAiUtils;

    @Operation(summary = "陪伴聊天（支持预设与自定义人格）")
    @PostMapping("/chat")
    public SaResult chat(@RequestBody CompanionChatRequest request) {
        String userMessage = StrUtil.trimToEmpty(request.getMessage());
        if (StrUtil.isBlank(userMessage)) {
            return SaResult.error("请输入聊天内容");
        }

        // 轻量风险提示，避免命中高危内容时直接调用模型
        String risk = zhipuAiUtils.detectRisk(userMessage);
        if ("HIGH_RISK".equalsIgnoreCase(risk)) {
            return SaResult.ok().setData("我感受到你情绪有些低落，建议立即联系老师、辅导员或可信赖的朋友，也可以拨打当地心理援助热线获得帮助。");
        }

        String role = StrUtil.blankToDefault(request.getRole(), "warm");
        String systemPrompt = buildPrompt(role, request.getCustomPrompt());

        List<ChatMessage> messages = Arrays.asList(
                new ChatMessage(ChatMessageRole.SYSTEM.value(), systemPrompt),
                new ChatMessage(ChatMessageRole.USER.value(), userMessage)
        );

        // 使用轻量模型保证响应时延；如需更高质量可切换为 glm-4
        String reply = zhipuAiUtils.chat(messages, "glm-4-flash");
        return SaResult.ok().setData(reply);
    }

    private String buildPrompt(String role, String customPrompt) {
        String base = "你是校园心理陪伴助手，用中文回复，语气自然，不暴露AI身份。回答控制在120字以内，先共情再给出可行的小建议。";
        switch (role) {
            case "rational":
                return base + "你是理性导师，逻辑清晰、直接指出问题核心，给出分步骤的建议。";
            case "custom":
                if (StrUtil.isNotBlank(customPrompt)) {
                    return customPrompt + " 始终保持上述设定交流，并用中文回答，语言自然、简洁。";
                }
                return base + "用户未提供自定义设定，请以温和的朋友口吻交流。";
            case "warm":
            default:
                return base + "你是知心伙伴，语气温柔、善解人意，侧重安慰与陪伴。";
        }
    }

    @Data
    private static class CompanionChatRequest {
        private String message;
        private String role;
        private String customPrompt;
    }
}

