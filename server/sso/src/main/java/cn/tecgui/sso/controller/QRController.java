package cn.tecgui.sso.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import cn.tecgui.sso.utils.ServletUtils;
import cn.tecgui.sso.utils.UIDUtils;
import cn.tecgui.sso.utils.date.TimeMap;
import cn.tecgui.sso.utils.ip.IPInfo;
import cn.tecgui.sso.utils.ip.IPService;
import cn.tecgui.sso.utils.qr.QRCodeService;
import cn.tecgui.sso.utils.sse.DeviceInfo;
import cn.tecgui.sso.utils.sse.SseClient;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/qr/sse")
public class QRController {
    private final SseClient sseClient;
    private final QRCodeService qrCodeService;
    private final IPService ipService;

    public QRController(SseClient sseClient, QRCodeService qrCodeService, IPService ipService) {
        this.sseClient = sseClient;
        this.qrCodeService = qrCodeService;
        this.ipService = ipService;
    }

    /**
     * 创建连接。
     *
     * @param uid 用户的唯一标识符。
     * @return 返回一个SseEmitter对象，该对象用于发送服务器发送事件（Server-Sent Events）。
     * @throws IOException 如果发生输入/输出错误时抛出此异常。
     */
    @SaIgnore
    @GetMapping("/create")
    public SseEmitter createConnect(String uid) throws IOException {
        SseEmitter sseEmitter = sseClient.createSse(uid);
        String content = "http://tecgui.cn/?uid=" + uid + "&d=m&t=" + System.currentTimeMillis();
        String qr = qrCodeService.crateQRCode(content, 300, 300);
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> data = new HashMap<>();
        data.put("qr", qr);
        data.put("time", System.currentTimeMillis());
        data.put("code", 200);
        sseEmitter.send(objectMapper.writeValueAsString(data));
        IPInfo ipInfo = ipService.getIpAddress(ServletUtils.getClientIP());
        UserAgent userAgent = UserAgentUtil.parse(ServletUtils.getRequest().getHeader("User-Agent"));
        DeviceInfo deviceInfo = new DeviceInfo(userAgent.getOs().getName(), ipInfo.getIp(), ipInfo.getRegion());
        sseClient.setInfo(uid, deviceInfo);
        return sseEmitter;
    }

    /**
     * 刷新用户二维码。
     *
     * @param uid 用户的唯一标识符。
     * @return 如果操作成功，返回一个包含二维码、时间戳和状态码的SaResult对象；否则抛出IOException异常。
     */
    @SaIgnore
    @GetMapping("/refresh")
    public SaResult refresh(String uid) throws IOException {
        String content = "http://tecgui.cn/?uid=" + uid + "&d=m&t=" + System.currentTimeMillis();
        String qr = qrCodeService.crateQRCode(content, 300, 300);
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> data = new HashMap<>();
        data.put("qr", qr);
        data.put("time", System.currentTimeMillis());
        data.put("code", 200);
        sseClient.sendMessage(uid, String.valueOf(UIDUtils.getUid()), objectMapper.writeValueAsString(data));
        return SaResult.ok();
    }

    /**
     * 扫描二维码。
     *
     * @param uid     用户的唯一标识符。
     * @param timeout 超时时间，单位为秒。
     * @return 如果扫描成功，返回包含设备信息的SaResult对象；如果二维码已过期，返回错误码401和错误信息"二维码已过期"的SaResult对象。
     * @throws JsonProcessingException 当处理JSON数据时发生错误。
     */
    @GetMapping("/scan")
    public SaResult scan(String uid, String timeout) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> data = new HashMap<>();
        if (TimeMap.getTimeout(Long.parseLong(timeout), 1)) {
            DeviceInfo deviceInfo = sseClient.getInfo(uid);
            data.put("scan", true);
            data.put("code", 201);
            sseClient.sendMessage(uid, String.valueOf(UIDUtils.getUid()), objectMapper.writeValueAsString(data));
            Map<String, Object> result = new HashMap<>();
            result.put("device", deviceInfo.getDevice());
            result.put("region", deviceInfo.getRegion());
            return SaResult.ok("success").setData(result);
        } else {
            data.put("timeout", true);
            data.put("code", 203);
            sseClient.sendMessage(uid, String.valueOf(UIDUtils.getUid()), objectMapper.writeValueAsString(data));
            return SaResult.error().setCode(401).setMsg("二维码已过期");
        }
    }

    /**
     * 确认用户登录。
     *
     * @param uid     用户的唯一标识符。
     * @param timeout 超时时间，单位为毫秒。
     * @param token   用户的token。
     * @return 如果二维码在规定时间内被扫描，返回一个包含"scan":true,"code":202,"token":token,"timeout":token的超时时间的SaResult对象；如果二维码已过期，返回一个包含"timeout":true,"code":203的SaResult对象。
     * @throws JsonProcessingException 当处理JSON数据时发生错误。
     */
    @GetMapping("/confirm")
    public SaResult confirm(String uid, String timeout, String token) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> data = new HashMap<>();
        if (TimeMap.getTimeout(Long.parseLong(timeout), 1)) {
            data.put("scan", true);
            data.put("code", 202);
            data.put("token", token);
            data.put("timeout", StpUtil.getTokenTimeout(token));
            sseClient.sendMessage(uid, String.valueOf(UIDUtils.getUid()), objectMapper.writeValueAsString(data));
            return SaResult.error().setCode(200).setMsg("登录成功");
        } else {
            data.put("timeout", true);
            data.put("code", 203);
            sseClient.sendMessage(uid, String.valueOf(UIDUtils.getUid()), objectMapper.writeValueAsString(data));
            return SaResult.error().setCode(401).setMsg("二维码已过期");
        }
    }

    /**
     * 关闭指定用户的连接。
     *
     * @param uid 需要关闭连接的用户的唯一标识符。
     */
    @GetMapping("/close")
    public void closeConnect(String uid) {
        sseClient.deleteInfo(uid);
        sseClient.closeSse(uid);
    }
}
