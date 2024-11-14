package cn.tecgui.bigdata.controller.app;

import cn.tecgui.bigdata.components.SseClient;
import cn.tecgui.bigdata.service.app.AppMessageService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/message/sse")
public class MessageSSEController {

    private final SseClient sseClient;
    private final AppMessageService appMessageService;
    private final ObjectMapper objectMapper;

    public MessageSSEController(SseClient sseClient, AppMessageService appMessageService, ObjectMapper objectMapper) {
        this.sseClient = sseClient;
        this.appMessageService = appMessageService;
        this.objectMapper = objectMapper;
    }

    /**
     * 创建消息。
     * @return 返回"success"字符串，表示消息创建成功。
     */
    @GetMapping("/create")
    public SseEmitter createClient(@Param("uid") String uid) {
        return sseClient.createSse(uid);
    }

    /**
     * 创建消息。
     * @return 返回"success"字符串，表示消息创建成功。
     */
    @GetMapping("/close")
    public String closeClient(@Param("uid") String uid) {
        sseClient.closeSse(uid);
        return "close";
    }  
}
