package cn.tecgui.sso.captcha.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaRepData implements Serializable {
    private String originalImageBase64;
    private Point point;
    private String jigsawImageBase64;
    private String token;
    private String secretKey;
    private boolean result;
    private boolean opAdmin;
}
