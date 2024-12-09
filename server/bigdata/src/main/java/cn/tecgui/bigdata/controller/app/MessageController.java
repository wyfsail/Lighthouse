package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.components.SseClient;
import cn.tecgui.bigdata.domain.app.AppMessage;
import cn.tecgui.bigdata.entity.vo.app.MessageReadVO;
import cn.tecgui.bigdata.entity.vo.app.MessageSSEVO;
import cn.tecgui.bigdata.service.app.AppMessageService;
import cn.tecgui.bigdata.utils.UUIDUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/message")
@Tag(name = "消息http接口")
public class MessageController {

    private final SseClient sseClient;
    private final AppMessageService appMessageService;
    private final ObjectMapper objectMapper;

    public MessageController(SseClient sseClient, AppMessageService appMessageService, ObjectMapper objectMapper) {
        this.sseClient = sseClient;
        this.appMessageService = appMessageService;
        this.objectMapper = objectMapper;
    }

    /**
     * 发送消息。
     *
     * @param msg 需要发送的消息内容。
     * @return 如果消息发送成功，返回SaResult.ok()；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "发送消息", kind = OPerationEnum.INSERT)
    @Operation(summary = "发送消息")
    @PostMapping("/send")
    public SaResult sendMsg(@RequestBody MessageSSEVO msg) throws JsonProcessingException {
        // 处理消息
        AppMessage appMessage = new AppMessage();
        appMessage.setContent(msg.getMessage());
        appMessage.setTitle(msg.getTitle());
        appMessage.setSender(Long.parseLong(msg.getSender()));
        appMessage.setReceiver(Long.parseLong(msg.getReceiver()));
        MessageSSEVO messageSSEVO = new MessageSSEVO(msg);
        sseClient.sendMessage(msg.getReceiver(), UUIDUtils.getUUID(), objectMapper.writeValueAsString(messageSSEVO));
        appMessageService.save(appMessage);
        return SaResult.ok("发送成功");
    }

    /**
     * 发送消息。
     *
     * @param msg 需要发送的消息内容。
     * @return 如果消息发送成功，返回SaResult.ok()；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "已读消息", kind = OPerationEnum.UPDATE)
    @Operation(summary = "消息已读")
    @PostMapping("/read")
    public SaResult readMsg(@RequestBody MessageReadVO msg) {
        boolean flag = appMessageService.updateReadStatusByUidAndMessageId(msg.getUid(), msg.getMessageId());
        if (flag) {
            return SaResult.ok("成功");
        } else {
            return SaResult.error("失败");
        }
    }


    /**
     * 获取消息列表。
     *
     * @return 返回一个包含所有消息的SaResult对象，消息按照创建时间降序排列，且接收者或发送者为当前登录用户。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "消息列表", kind = OPerationEnum.UPDATE)
    @Operation(summary = "我的消息列表")
    @GetMapping("/my/list")
    public SaResult list() {
        QueryWrapper<AppMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("create_time");
        queryWrapper.eq("receiver", StpUtil.getLoginId()).or().eq("sender", StpUtil.getLoginId());
        return SaResult.ok().setData(appMessageService.list());
    }

    /**
     * 发送消息。
     *
     * @return 如果消息发送成功，返回SaResult.ok()；否则抛出异常。
     */
    @OperationLog(type = LogTypeEnum.MESSAGE, msg = "删除消息", kind = OPerationEnum.DELETE)
    @Operation(summary = "删除消息")
    @PostMapping("/delete")
    public SaResult delete(@RequestBody String id) {
        QueryWrapper<AppMessage> appMessageQueryWrapper = new QueryWrapper<>();
        appMessageQueryWrapper.eq("id", id);
        boolean flag = appMessageService.remove(appMessageQueryWrapper);
        if (flag) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }
}
