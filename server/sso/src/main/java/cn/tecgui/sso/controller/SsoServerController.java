package cn.tecgui.sso.controller;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.sign.SaSignUtil;
import cn.dev33.satoken.sso.config.SaSsoServerConfig;
import cn.dev33.satoken.sso.processor.SaSsoServerProcessor;
import cn.dev33.satoken.sso.template.SaSsoUtil;
import cn.dev33.satoken.sso.util.SaSsoConsts;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaFoxUtil;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import cn.tecgui.sso.domain.SysUser;
import cn.tecgui.sso.service.SysUserService;
import cn.tecgui.sso.utils.SecureUtils;
import cn.tecgui.sso.utils.ServletUtils;
import cn.tecgui.sso.utils.ip.IPService;
import com.dtflys.forest.Forest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

/**
 * Sa-Token-SSO Server端 Controller
 */
@RestController
public class SsoServerController {
    private final IPService ipService;

    private final SysUserService sysUserService;

    public SsoServerController(IPService ipService, SysUserService sysUserService) {
        this.ipService = ipService;
        this.sysUserService = sysUserService;
    }

    @RequestMapping("/sso/*")
    public Object ssoRequest() {
        return SaSsoServerProcessor.instance.dister();
    }

    @RequestMapping("/sso/getRedirectUrl")
    public SaResult getRedirectUrl(String redirect, String mode, String client) {
        // 未登录情况下，返回 code=401
        if (!StpUtil.isLogin()) {
            return SaResult.code(401);
        }
        // 已登录情况下，构建 redirectUrl
        redirect = SaFoxUtil.decoderUrl(redirect);
        if (SaSsoConsts.MODE_SIMPLE.equals(mode)) {
            // 模式一
            SaSsoUtil.checkRedirectUrl(redirect);
            return SaResult.data(redirect);
        } else {
            // 模式二或模式三
            String redirectUrl = SaSsoUtil.buildRedirectUrl(StpUtil.getLoginId(), client, redirect);
            return SaResult.data(redirectUrl);
        }
    }

    @GetMapping("/sso/getData")
    public SaResult getUserInfo(String apiType, String loginId) {
        System.out.println("apiType=" + apiType);
        System.out.println("loginId=" + loginId);

        // 校验签名：只有拥有正确秘钥发起的请求才能通过校验
        SaSignUtil.checkRequest(SaHolder.getRequest());
        SysUser sysUser=sysUserService.selectUserByUserUid(Long.parseLong(loginId));
        Map<String,Object> result=new HashMap<>();
        result.put("id", sysUser.getUid());
        result.put("nickName", sysUser.getNickname());
        result.put("userName", sysUser.getUsername());
        result.put("sex", sysUser.getSex());
        result.put("age", sysUser.getAge());
        result.put("avatar", sysUser.getAvatar());
        result.put("area", sysUser.getArea());
        result.put("email", sysUser.getEmail());
        result.put("phone", sysUser.getPhone());
        // 自定义返回结果（模拟）
        return SaResult.ok().setData(result);

    }

    /**
     * 配置SSO相关参数
     */
    @Autowired
    private void configSso(SaSsoServerConfig ssoServer) {
        ssoServer.notLoginView = () -> {
            return new ModelAndView("login.html");
        };
        ssoServer.doLoginHandle = (name, pwd) -> {
            UserAgent userAgent = UserAgentUtil.parse(ServletUtils.getRequest().getHeader("User-Agent"));
            SysUser sysUser=sysUserService.selectUserByUsername(name);
            if(sysUser.getPassword().equals(SecureUtils.encryptStrPassword(pwd))) {
                StpUtil.login(sysUser.getUid(),new SaLoginModel()
                        .setDevice(userAgent.getOs().getName()));
                return SaResult.ok("登录成功").setData(StpUtil.getTokenValue());
            }
            return SaResult.error("登录失败");
        };
        ssoServer.setHomeRoute("/servers");
        ssoServer.sendHttp = url -> {
            try {
                System.out.println("------ 发起请求：" + url);
                String resStr = Forest.get(url).executeAsString();
                System.out.println("------ 请求结果：" + resStr);
                return resStr;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        };
    }

}

