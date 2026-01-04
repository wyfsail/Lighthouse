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
import cn.tecgui.sso.domain.SysUserVo;
import cn.tecgui.sso.service.SysUserService;
import cn.tecgui.sso.utils.SecureUtils;
import cn.tecgui.sso.utils.ServletUtils;
import cn.tecgui.sso.utils.ip.IPInfo;
import cn.tecgui.sso.utils.ip.IPService;
import com.anji.captcha.model.vo.CaptchaVO;
import com.dtflys.forest.Forest;
import com.fasterxml.jackson.core.JsonProcessingException;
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
    private final SysUserService sysUserService;
    private final IPService ipService;

    public SsoServerController(SysUserService sysUserService, IPService ipService) {
        this.sysUserService = sysUserService;
        this.ipService = ipService;
    }

    /**
     * 处理SSO请求。
     *
     * @return 返回SaSsoServerProcessor实例的dister方法的结果。
     */
    @RequestMapping("/sso/*")
    public Object ssoRequest() {
        return SaSsoServerProcessor.instance.dister();
    }

    /**
     * 获取重定向URL。
     *
     * @param redirect 需要重定向的URL。
     * @param mode     模式，可以是简单模式或其他模式。
     * @param client   客户端信息。
     * @return 如果用户已登录，返回处理后的重定向URL；如果用户未登录，返回401错误码。
     */
    @RequestMapping("/sso/getRedirectUrl")
    public SaResult getRedirectUrl(String redirect, String mode, String client) {
        if (!StpUtil.isLogin()) {
            return SaResult.code(401);
        }
        redirect = SaFoxUtil.decoderUrl(redirect);
        if (SaSsoConsts.MODE_SIMPLE.equals(mode)) {
            SaSsoUtil.checkRedirectUrl(redirect);
            return SaResult.data(redirect);
        } else {
            String redirectUrl = SaSsoUtil.buildRedirectUrl(StpUtil.getLoginId(), client, redirect);
            return SaResult.data(redirectUrl);
        }
    }

    // 当前是否登录

    /**
     * 检查用户是否登录。
     *
     * @return 如果用户已登录，返回true；否则返回false。
     */
    @RequestMapping("/sso/isLogin")
    public Object isLogin() {
        return SaResult.data(StpUtil.isLogin());
    }

    /**
     * 获取用户信息。
     *
     * @param apiType API类型。
     * @param loginId 登录ID。
     * @return 返回包含用户信息的SaResult对象，包括uid、nickName、userName、sex、age、avatar、area、email、phone和description等字段。
     */
    @GetMapping("/sso/getData")
    public SaResult getUserInfo(String apiType, String loginId) {
        System.out.println("apiType=" + apiType);
        System.out.println("loginId=" + loginId);
        SaSignUtil.checkRequest(SaHolder.getRequest());
        SysUser sysUser = sysUserService.selectUserByUserUid(Long.parseLong(loginId));
        Map<String, Object> result = new HashMap<>();
        result.put("uid", sysUser.getUid());
        result.put("nickName", sysUser.getNickname());
        result.put("userName", sysUser.getUsername());
        result.put("sex", sysUser.getSex());
        result.put("age", sysUser.getAge());
        result.put("avatar", sysUser.getAvatar());
        result.put("area", sysUser.getArea());
        result.put("email", sysUser.getEmail());
        result.put("phone", sysUser.getPhone());
        result.put("description", sysUser.getDescription());
        result.put("insertTime", sysUser.getInsertTime());
        result.put("updateTime", sysUser.getUpdateTime());
        return SaResult.ok().setData(result);
    }

    /**
     * 获取用户数据。
     *
     * @param uid 用户的UID。
     * @return 返回一个包含用户信息的SaResult对象，包括用户的UID、昵称、用户名、性别、年龄、头像、地区、邮箱、电话、地址和描述等信息。
     */
    @GetMapping("/sso/getUserData")
    public SaResult getUserInfoData(String uid) throws JsonProcessingException {
        SaSignUtil.checkRequest(SaHolder.getRequest());
        SysUser sysUser = sysUserService.selectUserByUserUid(Long.parseLong(uid));
        SysUserVo sysUserVO = new SysUserVo(sysUser);
        return SaResult.ok().setData(sysUserVO);
    }

    /**
     * 更新用户数据
     */
    @RequestMapping("/sso/updateUserData")
    public SaResult updateUserData(String uid, String avatar) {
        SaSignUtil.checkRequest(SaHolder.getRequest());
        if (uid == null) {
            return SaResult.error("uid不能为空");
        }
        long userId = Long.parseLong(uid);
        if (avatar != null) {
            sysUserService.updateUserAvatar(userId, avatar);
        }
        return SaResult.ok("更新成功");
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
            String captchaVerification = SaHolder.getRequest().getParam("verification[captchaVerification]");
            System.out.println(captchaVerification);
            captchaVO.setCaptchaVerification(captchaVerification);
//            ResponseModel response = captchaService.verification(captchaVO);
            UserAgent userAgent = UserAgentUtil.parse(ServletUtils.getRequest().getHeader("User-Agent"));
            SysUser sysUser = sysUserService.selectUserByUsername(name);
            IPInfo ipInfo = ipService.getIpAddress(ServletUtils.getClientIP());
            if (sysUser == null) {
                return SaResult.error("账号不存在");
            } else {
                if (sysUser.getPassword().equals(SecureUtils.encryptStrPassword(pwd))) {
                    StpUtil.login(sysUser.getUid(), new SaLoginModel()
                            .setDevice(userAgent.getOs().getName())
                            .setExtra("ip", ipInfo.getIp())
                            .setExtra("region", ipInfo.getRegion())
                            .setExtra("type", ipInfo.getType())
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

