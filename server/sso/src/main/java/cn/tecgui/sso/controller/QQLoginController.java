package cn.tecgui.sso.controller;

import me.zhyd.oauth.config.AuthConfig;
import me.zhyd.oauth.request.AuthQqRequest;
import me.zhyd.oauth.model.AuthCallback;
import me.zhyd.oauth.request.AuthRequest;
import me.zhyd.oauth.utils.AuthStateUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@RestController
@RequestMapping("/oauth/qq")
public class QQLoginController {
    
    @Value("${oauth.qq.appId}")
    private String appId;
    
    @Value("${oauth.qq.secretKey}")
    private String secretKey;
    
    @Value("${oauth.qq.callback}")
    private String callback;

    /**
     * 对授权请求进行渲染。
     * @param response HttpServletResponse对象，用于发送重定向响应。
     * @throws IOException 如果发生输入/输出错误。
     */
    @RequestMapping("/render")
    public void renderAuth(HttpServletResponse response) throws IOException {
        AuthRequest authRequest = getAuthRequest();
        response.sendRedirect(authRequest.authorize(AuthStateUtils.createState()));
    }

    /**
     * 处理登录回调。
     * @param callback 认证回调对象，包含了用户认证的相关信息。
     * @return 返回登录结果，如果登录成功，返回登录成功后的用户信息；否则返回错误信息。
     */
    @RequestMapping("/callback")
    public Object login(AuthCallback callback) {
        AuthRequest authRequest = getAuthRequest();
        return authRequest.login(callback);
    }

    /**
     * 获取授权请求。
     * @return 返回一个新的AuthQqRequest对象，该对象包含了客户端ID、客户端密钥和重定向URI等信息。
     */
    private AuthRequest getAuthRequest() {
        return new AuthQqRequest(AuthConfig.builder()
                .clientId(appId)
                .clientSecret(secretKey)
                .redirectUri(callback)
                .build());
    }
}

