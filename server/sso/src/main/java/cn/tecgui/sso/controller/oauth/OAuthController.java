package cn.tecgui.sso.controller.oauth;

import cn.tecgui.sso.controller.oauth.cache.AuthStateRedisCache;
import cn.tecgui.sso.controller.oauth.service.UserService;
import cn.tecgui.sso.domain.SocialUser;
import cn.tecgui.sso.service.ISocialUserAuthService;
import cn.tecgui.sso.service.ISocialUserService;
import cn.tecgui.sso.service.SysUserService;
import com.alibaba.fastjson.JSONObject;
import com.xkcoding.http.config.HttpConfig;
import lombok.extern.slf4j.Slf4j;
import me.zhyd.oauth.config.AuthConfig;
import me.zhyd.oauth.enums.scope.*;
import me.zhyd.oauth.exception.AuthException;
import me.zhyd.oauth.model.AuthCallback;
import me.zhyd.oauth.model.AuthResponse;
import me.zhyd.oauth.model.AuthToken;
import me.zhyd.oauth.model.AuthUser;
import me.zhyd.oauth.request.*;
import me.zhyd.oauth.utils.AuthScopeUtils;
import me.zhyd.oauth.utils.AuthStateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@Slf4j
@Controller
@RequestMapping("/oauth")
public class OAuthController {

    @Autowired
    private AuthStateRedisCache stateRedisCache;
    @Autowired
    private UserService userService;
    
    private final ISocialUserAuthService socialUserAuthService;
    
    private final ISocialUserService socialUserService;
    
    private final SysUserService sysUserService;

    public OAuthController(ISocialUserAuthService socialUserAuthService, ISocialUserService socialUserService, SysUserService sysUserService) {
        this.socialUserAuthService = socialUserAuthService;
        this.socialUserService = socialUserService;
        this.sysUserService = sysUserService;
    }

    /**
     * 处理授权请求并重定向到授权URL。
     * @param source 授权来源。
     * @param response HTTP响应对象。
     * @throws IOException 如果发生输入/输出错误。
     */
    @RequestMapping("/{source}")
    @ResponseBody
    public void renderAuth(@PathVariable("source") String source, HttpServletResponse response,HttpServletRequest request,String uri) throws IOException {
        log.info("进入render：" + source);
        AuthRequest authRequest = getAuthRequest(source);
        String authorizeUrl = authRequest.authorize(AuthStateUtils.createState());
        HttpSession session = request.getSession();
        session.setAttribute("uri",uri);
        log.info(authorizeUrl);
        response.sendRedirect(authorizeUrl);
    }
    
    /**
     * 处理登录回调。
     * @param source 来源标识，用于区分不同的登录方式。
     * @param callback 认证回调对象，包含了登录过程中的相关信息。
     * @param request HTTP请求对象，包含了请求的所有信息。
     * @return 如果登录成功，返回重定向到用户列表页面的ModelAndView；如果登录失败，返回包含错误信息的ModelAndView。
     */
    @RequestMapping("/callback/{source}")
    public void login(@PathVariable("source") String source, AuthCallback callback, HttpServletRequest request,HttpServletResponse response) throws IOException {
        log.info("进入callback：" + source + " callback params：" + JSONObject.toJSONString(callback));
        AuthRequest authRequest = getAuthRequest(source);
        AuthResponse<AuthUser> result = authRequest.login(callback);
        log.info(JSONObject.toJSONString(result));
        HttpSession session = request.getSession();
        String uri = (String) session.getAttribute("uri");
        String url="";
        if (result.ok()) {
            System.out.println(result.getData());
            userService.save(result.getData());
            if(uri!=null){
                if(uri.contains("?")){
                    url=uri;
                }else{
                    url="/servers";
                }
            }else{
                url="/servers";
            }
        }else{
            url="/sso/auth";
        }
        response.sendRedirect(url);
    }

    /**
     * 撤销用户的授权状态。
     * @param source 授权来源，例如：微信、QQ等。
     * @param uuid 用户的唯一标识符。
     * @return 如果用户存在并且授权状态成功收回，返回成功的响应；如果用户不存在或者授权状态收回失败，返回错误的响应；如果在处理过程中发生异常，返回异常的错误信息。
     */
    @RequestMapping("/revoke/{source}/{uuid}")
    @ResponseBody
    public Response revokeAuth(@PathVariable("source") String source, @PathVariable("uuid") String uuid) throws IOException {
        AuthRequest authRequest = getAuthRequest(source.toLowerCase());

        AuthUser user = userService.getByUuid(uuid);
        if (null == user) {
            return Response.error("用户不存在");
        }
        AuthResponse<AuthToken> response = null;
        try {
            response = authRequest.revoke(user.getToken());
            if (response.ok()) {
                userService.remove(user.getUuid());
                return Response.success("用户 [" + user.getUsername() + "] 的 授权状态 已收回！");
            }
            return Response.error("用户 [" + user.getUsername() + "] 的 授权状态 收回失败！" + response.getMsg());
        } catch (AuthException e) {
            return Response.error(e.getErrorMsg());
        }
    }

    /**
     * 刷新用户的授权信息。
     * @param source 授权来源，例如：github、gitlab等。
     * @param uuid 用户的唯一标识符。
     * @return 如果用户存在并且授权信息刷新成功，返回包含新accessToken的成功响应；如果用户不存在或者授权信息刷新失败，返回错误响应。
     */
    @RequestMapping("/refresh/{source}/{uuid}")
    @ResponseBody
    public Object refreshAuth(@PathVariable("source") String source, @PathVariable("uuid") String uuid) {
        AuthRequest authRequest = getAuthRequest(source.toLowerCase());

        AuthUser user = userService.getByUuid(uuid);
        if (null == user) {
            return Response.error("用户不存在");
        }
        AuthResponse<AuthToken> response = null;
        try {
            response = authRequest.refresh(user.getToken());
            if (response.ok()) {
                user.setToken(response.getData());
                userService.save(user);
                return Response.success("用户 [" + user.getUsername() + "] 的 access token 已刷新！新的 accessToken: " + response.getData().getAccessToken());
            }
            return Response.error("用户 [" + user.getUsername() + "] 的 access token 刷新失败！" + response.getMsg());
        } catch (AuthException e) {
            return Response.error(e.getErrorMsg());
        }
    }
    
    @Value("${oauth.gitee.secretKey}")
    private String giteeSecretKey;
    @Value("${oauth.gitee.clientId}")
    private String giteeClientId;
    @Value("${oauth.gitee.callback}")
    private String giteeCallback;
    @Value("${oauth.github.callback}")
    private String githubCallback;
    @Value("${oauth.github.clientId}")
    private String githubClientId;
    @Value("${oauth.github.secretKey}")
    private String githubClientSecret;
    @Value("${oauth.qq.appId}")
    private String qqAppId;
    @Value("${oauth.qq.secretKey}")
    private String qqAppSecret;
    @Value("${oauth.qq.callback}")
    private String qqCallback;
    private AuthRequest getAuthRequest(String source) {
        AuthRequest authRequest = null;
        switch (source.toLowerCase()) {
            case "github":
                authRequest = new AuthGithubRequest(AuthConfig.builder()
                        .clientId(githubClientId)
                        .clientSecret(githubClientSecret)
                        .redirectUri(githubCallback)
                        .scopes(AuthScopeUtils.getScopes(AuthGithubScope.values()))
                        .build(), stateRedisCache);
                break;
            case "gitee":
                authRequest = new AuthGiteeRequest(AuthConfig.builder()
                        .clientId(giteeClientId)
                        .clientSecret(giteeSecretKey)
                        .redirectUri(giteeCallback)
                        .scopes(AuthScopeUtils.getScopes(AuthGiteeScope.values()))
                        .build(), stateRedisCache);
                break;
            case "qq":
                authRequest = new AuthQqRequest(AuthConfig.builder()
                        .clientId(qqAppId)
                        .clientSecret(qqAppSecret)
                        .redirectUri(qqCallback)
                        .build());
                break;
            default:
                break;
        }
        System.out.println(authRequest);
        if (null == authRequest) {
            throw new AuthException("未获取到有效的Auth配置");
        }
        return authRequest;
    }
}