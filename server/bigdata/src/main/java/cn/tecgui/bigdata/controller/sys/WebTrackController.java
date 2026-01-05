package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.lang.Snowflake;
import cn.tecgui.bigdata.domain.mongo.IBaseInfo;
import cn.tecgui.bigdata.entity.bo.UserTrackMetrics;
import cn.tecgui.bigdata.entity.vo.strcing.BaseInfo;
import cn.tecgui.bigdata.entity.vo.strcing.WebEventInfo;
import cn.tecgui.bigdata.service.MongoPlusService;
import cn.tecgui.bigdata.service.sys.SysUserWebTrackService;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/sys/webTrack")
@Tag(name = "Web数据埋点")
public class WebTrackController {

    private static final Logger log = LoggerFactory.getLogger(WebTrackController.class);

    private final MongoPlusService mongoPlusService;
    private final SysUserWebTrackService sysUserWebTrackService;

    public WebTrackController(MongoPlusService mongoPlusService, SysUserWebTrackService sysUserWebTrackService) {
        this.mongoPlusService = mongoPlusService;
        this.sysUserWebTrackService = sysUserWebTrackService;
    }

    /**
     * @param data 需要打印的对象数据。
     * @return 返回一个表示操作成功的SaResult对象。
     */
    @PostMapping("/put")
    @Operation(summary = "埋点数据上报")
    @SaIgnore
    public SaResult track(@RequestBody WebEventInfo data) throws JsonProcessingException {
        Snowflake snowflake = new Snowflake(1, 1);
        long snow = snowflake.nextId();
        try{
            mongoPlusService.save(new IBaseInfo(snow, data.getBaseInfo()));
            for (Map<String, Object> res : data.getEventInfo()) {
                res.put("id", snow);
                mongoPlusService.save(res);
            }
            updateTrackingSummary(data);
        }catch (Exception e){
            log.error("Failed to save web track data", e);
        }
        return SaResult.ok();
    }

    private void updateTrackingSummary(WebEventInfo data) {
        if (data == null || data.getBaseInfo() == null || data.getBaseInfo().getUserUuid() == null) {
            return;
        }
        Long uid = parseUserUuid(data.getBaseInfo());
        if (uid == null) {
            return;
        }
        UserTrackMetrics metrics = extractMetrics(data);
        if (metrics == null) {
            return;
        }
        sysUserWebTrackService.upsert(uid, metrics);
    }

    private Long parseUserUuid(BaseInfo baseInfo) {
        try {
            return Long.valueOf(baseInfo.getUserUuid());
        } catch (Exception ignored) {
        }
        return null;
    }

    private UserTrackMetrics extractMetrics(WebEventInfo data) {
        UserTrackMetrics metrics = new UserTrackMetrics();
        if (data == null) {
            return metrics;
        }
        if (data.getEventInfo() != null) {
            for (Map<String, Object> event : data.getEventInfo()) {
                if (event == null) {
                    continue;
                }
                Object typeObj = event.get("eventType");
                if (typeObj == null) {
                    continue;
                }
                String type = typeObj.toString();
                switch (type) {
                    case "pv":
                        metrics.setPvCount(metrics.getPvCount() + 1);
                        break;
                    case "click":
                        metrics.setClickCount(metrics.getClickCount() + 1);
                        break;
                    case "error":
                        metrics.setErrorCount(metrics.getErrorCount() + 1);
                        break;
                    case "dwell":
                        metrics.setDwellCount(metrics.getDwellCount() + 1);
                        break;
                    default:
                }
                long eventTime = toLong(event.get("triggerTime"));
                if (eventTime <= 0) {
                    eventTime = toLong(event.get("sendTime"));
                }
                if (eventTime > metrics.getLastEventTime()) {
                    metrics.setLastEventTime(eventTime);
                    Object url = event.get("triggerPageUrl");
                    if (url != null) {
                        metrics.setLastPageUrl(url.toString());
                    }
                }
            }
        }
        long baseSendTime = data.getBaseInfo().getSendTime();
        if (baseSendTime > metrics.getLastEventTime()) {
            metrics.setLastEventTime(baseSendTime);
        }
        if (metrics.getLastPageUrl() == null && data.getBaseInfo().getPageId() != null) {
            metrics.setLastPageUrl(data.getBaseInfo().getPageId());
        }
        return metrics;
    }

    private long toLong(Object value) {
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        if (value instanceof String) {
            try {
                return Long.parseLong((String) value);
            } catch (NumberFormatException ignored) {
            }
        }
        return 0L;
    }
}
