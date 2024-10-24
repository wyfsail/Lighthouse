package cn.tecgui.sso.captcha.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaResponse implements Serializable {
    private String repCode;
    private CaptchaRepData repData;
    private boolean success;
    private boolean error;
}
