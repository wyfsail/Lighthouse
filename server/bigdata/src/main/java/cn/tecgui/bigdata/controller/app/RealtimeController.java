package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.utils.RealtimeUrlBuilder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/app/ai/realtime")
@Tag(name = "AI - Realtime")
public class RealtimeController {

    private static final String REALTIME_API_KEY = "e2cbedc8b24b449da7458b73fe0594c2.dhzaRhvdP3tQ6z4i";

    @Operation(summary = "获取 GLM-Realtime 签名 WebSocket URL")
    @GetMapping("/url")
    public SaResult getRealtimeUrl() {
        String signedUrl = RealtimeUrlBuilder.buildSignedUrl(REALTIME_API_KEY);
        if (signedUrl == null) {
            return SaResult.error("生成实时连接失败");
        }
        return SaResult.ok().setData(Collections.singletonMap("url", signedUrl));
    }
}

