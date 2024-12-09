package cn.tecgui.bigdata.components;

import cn.hutool.core.util.StrUtil;
import cn.tecgui.bigdata.entity.components.DeviceInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class SseClient {
    private static final Map<String, SseEmitter> sseEmitterMap = new ConcurrentHashMap<>();
    private static final Map<String, DeviceInfo> infos = new ConcurrentHashMap<>();

    /**
     * 创建SseEmitter实例。
     *
     * @param uid 用户的唯一标识符。
     * @return 返回一个SseEmitter实例，该实例用于服务器发送事件（Server-Sent Events）。
     */
    public SseEmitter createSse(String uid) {
        //默认30秒超时,设置为0L则永不超时
        SseEmitter sseEmitter = new SseEmitter(0L);
        //完成后回调
        sseEmitter.onCompletion(() -> {
            log.info("[{}]结束连接...................", uid);
            sseEmitterMap.remove(uid);
        });
        //超时回调
        sseEmitter.onTimeout(() -> {
            log.info("[{}]连接超时...................", uid);
        });
        //异常回调
        sseEmitter.onError(
                throwable -> {
                    try {
                        log.info("[{}]连接异常,{}", uid, throwable.toString());
                        sseEmitter.send(SseEmitter.event()
                                .id(uid)
                                .name("发生异常！")
                                .data("发生异常请重试！")
                                .reconnectTime(3000));
                        sseEmitterMap.put(uid, sseEmitter);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
        );
        try {
            sseEmitter.send(SseEmitter.event().reconnectTime(5000));
        } catch (IOException e) {
            e.printStackTrace();
        }
        sseEmitterMap.put(uid, sseEmitter);
        log.info("[{}]创建sse连接成功！", uid);
        return sseEmitter;
    }

    /**
     * 发送消息。
     *
     * @param uid       用户的唯一标识符。
     * @param messageId 消息的唯一标识符。
     * @param message   需要发送的消息内容。
     * @return 如果消息发送成功，返回true；否则返回false。
     */
    public boolean sendMessage(String uid, String messageId, String message) {
        if (StrUtil.isBlank(message)) {
            log.info("参数异常，msg为null");
            return false;
        }
        SseEmitter sseEmitter = sseEmitterMap.get(uid);
        if (sseEmitter == null) {
            log.info("消息推送失败uid:[{}],没有创建连接，请重试。", uid);
            return false;
        }
        try {
            sseEmitter.send(SseEmitter.event().id(messageId).reconnectTime(1 * 60 * 1000L).data(message));
            log.info("用户{},消息id:{},推送成功:{}", uid, messageId, message);
            return true;
        } catch (Exception e) {
            sseEmitterMap.remove(uid);
            log.info("用户{},消息id:{},推送异常:{}", uid, messageId, e.getMessage());
            sseEmitter.complete();
            return false;
        }
    }

    /**
     * 关闭指定用户的SSE连接。
     *
     * @param uid 需要关闭SSE连接的用户ID。
     */
    public void closeSse(String uid) {
        if (sseEmitterMap.containsKey(uid)) {
            SseEmitter sseEmitter = sseEmitterMap.get(uid);
            sseEmitter.complete();
            sseEmitterMap.remove(uid);
        } else {
            log.info("用户{} 连接已关闭", uid);
        }

    }

    /**
     * 设置设备信息。
     *
     * @param key   设备的键值。
     * @param value 设备的信息。
     */
    public void setInfo(String key, DeviceInfo value) {
        infos.put(key, value);
    }

    /**
     * 获取设备信息。
     *
     * @param key 需要查询的设备信息的键值。
     * @return 如果存在该键值对应的设备信息，返回该设备信息；否则返回null。
     */
    public DeviceInfo getInfo(String key) {
        return infos.get(key);
    }

    /**
     * 删除指定键的信息。
     *
     * @param key 需要删除信息的键。
     */
    public void deleteInfo(String key) {
        infos.remove(key);
    }
}
