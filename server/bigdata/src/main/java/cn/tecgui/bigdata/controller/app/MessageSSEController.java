package cn.tecgui.bigdata.controller.app;

import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.components.SseClient;
import cn.tecgui.bigdata.entity.vo.app.MessageSSEVO;
import cn.tecgui.bigdata.service.app.AppMessageService;
import cn.tecgui.bigdata.utils.UUIDUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/message/sse")
@Tag(name = "消息SSE接口")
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
     *
     * @return 返回"success"字符串，表示消息创建成功。
     */
    @GetMapping("/create")
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "创建消息连接", kind = OPerationEnum.OTHER)
    @Operation(summary = "建立消息连接")
    public SseEmitter createClient(@Param("uid") String uid) throws JsonProcessingException {
        SseEmitter sseEmitter = sseClient.createSse(uid);
        MessageSSEVO messageSSEVO = new MessageSSEVO();
        String message = objectMapper.writeValueAsString(messageSSEVO);
        sseClient.sendMessage(uid, UUIDUtils.getUUID(), message);
        return sseEmitter;
    }

    /**
     * 创建消息。
     *
     * @return 返回"success"字符串，表示消息创建成功。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "关闭消息连接", kind = OPerationEnum.OTHER)
    @Operation(summary = "关闭消息连接")
    @GetMapping("/close")
    public String closeClient(@Param("uid") String uid) {
        sseClient.closeSse(uid);
        return "close";
    }
}
