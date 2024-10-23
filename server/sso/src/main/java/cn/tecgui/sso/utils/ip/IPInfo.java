package cn.tecgui.sso.utils.ip;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IPInfo {
    private String ip;
    private String type;
    private String region;
}
