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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 提供移动端视频通话 AI 层的简单接入。
 */
@RestController
@RequestMapping("/app/ai/video")
@RequiredArgsConstructor
@Tag(name = "AI - 视频通话")
public class AiVideoController {

    private final ZhipuAiUtils zhipuAiUtils;

    @Operation(summary = "发起视频通话文本脚本")
    @PostMapping("/call")
    public SaResult startVideoCall(@RequestBody VideoCallRequest request) {
        String message = StrUtil.trimToEmpty(request.getMessage());
        if (StrUtil.isBlank(message)) {
            return SaResult.error("请输入想对视频数字人说的话");
        }

        List<ChatMessage> messages = Arrays.asList(
                new ChatMessage(ChatMessageRole.SYSTEM.value(), "你现在是一个温柔而贴心的视频数字人，正在倾听学生的情绪。"),
                new ChatMessage(ChatMessageRole.USER.value(), message)
        );

        String reply = zhipuAiUtils.chat(messages, "glm-4.7");

        Map<String, Object> data = new HashMap<>();
        data.put("transcript", reply);
        data.put("model", "glm-4.7");
        return SaResult.ok().setData(data);
    }

    @Data
    private static class VideoCallRequest {
        private String message;
    }
}

