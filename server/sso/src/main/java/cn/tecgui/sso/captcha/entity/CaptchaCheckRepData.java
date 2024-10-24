package cn.tecgui.sso.captcha.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaCheckRepData implements Serializable {
    private String captchaType;
    private String token;
    private boolean result;
    private boolean opAdmin;
}
