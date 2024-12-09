package cn.tecgui.sso.utils.ip;

import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class IPService {
    public IPInfo getIpAddress(String ip) {
        String type = AddressUtils.getRealAddressByIP(ip);
        String region = Objects.equals(type, "内网IP") ? "内网IP" : RegionUtils.getCityInfo(ip);
        return new IPInfo(ip, type, region);
    }
}
