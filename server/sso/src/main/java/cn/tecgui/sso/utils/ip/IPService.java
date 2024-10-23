package cn.tecgui.sso.utils.ip;

import cn.dev33.satoken.context.model.SaRequest;
import cn.tecgui.sso.utils.context.SaTokenContextForSpring;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

@Component
public class IPService {
    public IPInfo getIpAddress(HttpServletRequest request) {
        String ipAddress = request.getHeader("X-Forwarded-For");
        if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = request.getHeader("Proxy-Client-IP");
        }
        if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = request.getRemoteAddr();
        }
        String ip=ipAddress.split(",")[0];
        String type=AddressUtils.getRealAddressByIP(ip);
        String region= Objects.equals(type, "内网IP") ?"内网IP":RegionUtils.getCityInfo(ip);
        return new IPInfo(ip,type,region);
    }
}
