package cn.tecgui.bigdata.entity.vo.strcing;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaseInfo {
    private int clientHeight;
    private int clientWidth;
    private int colorDepth;
    private int pixelDepth;
    private String deviceId;
    private int screenWidth;
    private int screenHeight;
    private String vendor;
    private String platform;
    private String userUuid;
    private String sdkUserUuid;
    private Map<String, Object> ext;
    private String appName;
    private String appCode;
    private String pageId;
    private String sessionId;
    private String sdkVersion;
    private String ip;
    private long sendTime;
}