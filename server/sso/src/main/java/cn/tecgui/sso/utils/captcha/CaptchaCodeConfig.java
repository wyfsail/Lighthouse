package cn.tecgui.sso.utils.captcha;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "captcha.code")
public class CaptchaCodeConfig {
    private String prefix;
    private String type;
    private int timeout;
}
