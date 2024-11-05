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
import cn.tecgui.sso.service.AuthUserRoleService;
import cn.tecgui.sso.service.LogUserService;
import cn.tecgui.sso.service.SysUserService;
import cn.tecgui.sso.utils.SecureUtils;
import cn.tecgui.sso.utils.ServletUtils;
import cn.tecgui.sso.utils.ip.IPInfo;
import cn.tecgui.sso.utils.ip.IPService;
import com.anji.captcha.model.common.ResponseModel;
import com.anji.captcha.model.vo.CaptchaVO;
import com.anji.captcha.service.CaptchaService;
import com.dtflys.forest.Forest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.*;

/**
 * Sa-Token-SSO Server端 Controller
 */
@RestController
public class SsoServerController {
    private final SysUserService sysUserService;
    private final IPService ipService;

    public SsoServerController(SysUserService sysUserService, IPService ipService) {
        this.sysUserService = sysUserService;
        this.ipService = ipService;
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

    // 当前是否登录
    @RequestMapping("/sso/isLogin")
    public Object isLogin() {
        return SaResult.data(StpUtil.isLogin());
    }

    @GetMapping("/sso/getData")
    public SaResult getUserInfo(String apiType, String loginId) {
        System.out.println("apiType=" + apiType);
        System.out.println("loginId=" + loginId);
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
        result.put("description", sysUser.getDescription());
        return SaResult.ok().setData(result);
    }

    @GetMapping("/sso/getUserData")
    public SaResult getUserInfoData(String loginId,String uid) {
        System.out.println(uid);
        System.out.println("loginId=" + loginId);
        SaSignUtil.checkRequest(SaHolder.getRequest());
        SysUser sysUser = sysUserService.selectUserByUserUid(Long.parseLong(uid));
        Map<String, Object> result = new HashMap<>();
        result.put("id", sysUser.getUid());
        result.put("nickName", sysUser.getNickname());
        result.put("userName", sysUser.getUsername());
        result.put("sex", sysUser.getSex());
        result.put("age", sysUser.getAge());
        result.put("avatar", sysUser.getAvatar());
        result.put("area", sysUser.getArea());
        result.put("email", sysUser.getEmail());
        result.put("phone", sysUser.getPhone());
        result.put("address", sysUser.getAddress());
        result.put("description", sysUser.getDescription());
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
            CaptchaVO captchaVO = new CaptchaVO();
            String captchaVerification=SaHolder.getRequest().getParam("verification[captchaVerification]");
            System.out.println(captchaVerification);
            captchaVO.setCaptchaVerification(captchaVerification);
//            ResponseModel response = captchaService.verification(captchaVO);
            UserAgent userAgent = UserAgentUtil.parse(ServletUtils.getRequest().getHeader("User-Agent"));
            SysUser sysUser=sysUserService.selectUserByUsername(name);
            IPInfo ipInfo=ipService.getIpAddress(ServletUtils.getClientIP());
            if(sysUser==null){
                return SaResult.error("账号不存在");
            }else{
                if(sysUser.getPassword().equals(SecureUtils.encryptStrPassword(pwd))) {
                    StpUtil.login(sysUser.getUid(),new SaLoginModel()
                            .setDevice(userAgent.getOs().getName())
                            .setExtra("ip",ipInfo.getIp())
                            .setExtra("region",ipInfo.getRegion())
                            .setExtra("type",ipInfo.getType())
                    );
                    return SaResult.ok("登录成功").setData(StpUtil.getTokenValue());
                }
                return SaResult.error("密码错误");
            }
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

