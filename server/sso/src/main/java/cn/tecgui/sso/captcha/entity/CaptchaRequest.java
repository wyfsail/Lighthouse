package cn.tecgui.sso.captcha.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaRequest implements Serializable {
    private String captchaType;
    private String clientUid;
}
