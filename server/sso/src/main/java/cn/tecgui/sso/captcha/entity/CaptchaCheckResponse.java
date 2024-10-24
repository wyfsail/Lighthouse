package cn.tecgui.sso.captcha.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaCheckResponse implements Serializable {
    private String repCode;
    private CaptchaCheckRepData repData;
    private boolean success;
    private boolean error;
}
