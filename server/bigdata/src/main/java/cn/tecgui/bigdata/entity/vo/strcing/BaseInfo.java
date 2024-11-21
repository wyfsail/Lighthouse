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

    public BaseInfo(BaseInfo baseInfo) {
        this.clientHeight = baseInfo.getClientHeight();
        this.clientWidth = baseInfo.getClientWidth();
        this.colorDepth = baseInfo.getColorDepth();
        this.pixelDepth = baseInfo.getPixelDepth();
        this.deviceId = baseInfo.getDeviceId();
        this.screenWidth = baseInfo.getScreenWidth();
        this.screenHeight = baseInfo.getScreenHeight();
        this.vendor = baseInfo.getVendor();
        this.platform = baseInfo.getPlatform();
        this.userUuid = baseInfo.getUserUuid();
        this.sdkUserUuid = baseInfo.getSdkUserUuid();
        this.ext = baseInfo.getExt();
        this.appName = baseInfo.getAppName();
        this.appCode = baseInfo.getAppCode();
        this.pageId = baseInfo.getPageId();
        this.sessionId = baseInfo.getSessionId();
        this.sdkVersion = baseInfo.getSdkVersion();
        this.ip = baseInfo.getIp();
        this.sendTime = baseInfo.getSendTime();
    }
}