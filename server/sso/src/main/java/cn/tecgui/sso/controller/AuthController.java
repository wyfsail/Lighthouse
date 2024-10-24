package cn.tecgui.sso.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.sso.domain.SysClient;
import cn.tecgui.sso.domain.SysUser;
import cn.tecgui.sso.service.SysClientService;
import cn.tecgui.sso.service.SysUserService;
import com.anji.captcha.model.common.ResponseModel;
import com.anji.captcha.model.vo.CaptchaVO;
import com.anji.captcha.service.CaptchaService;
import com.anji.captcha.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final SysUserService sysUserService;
    private final SysClientService sysClientService;
    private final CaptchaService captchaService;

    public AuthController(SysUserService sysUserService, SysClientService sysClientService, CaptchaService captchaService) {
        this.sysUserService = sysUserService;
        this.sysClientService = sysClientService;
        this.captchaService = captchaService;
    }

    @SaIgnore
    @PostMapping("/sign")
    public SaResult sign(String name, String pwd) {
        SysUser sysUser=new SysUser(name,pwd);
        return sysUserService.insertUser(sysUser);
    }

    @SaIgnore
    @GetMapping("/servers")
    public SaResult servers() {
        List<SysClient> list=sysClientService.selectList();
        for (int i = 0; i < list.size(); i++) {
            SysClient sysClient=list.get(i);
            sysClient.setUrl("/sso/auth?redirect="+sysClient.getUrl()+"&clientId="+sysClient.getClientId()+"&back="+sysClient.getUrl());
            list.set(i,sysClient);
        }
        return SaResult.ok().setData(list);
    }

    // SSO-Server：获取用户信息
    @GetMapping("/getUserInfo")
    public SaResult ssoGetUserInfo() {
        return SaResult.get(200,"success",sysUserService.selectUserByUserUid(StpUtil.getLoginIdAsLong()));
    }

    @GetMapping("/captcha/get") // 获取图片
    public SaResult get(CaptchaVO data, HttpServletRequest request) {
        assert request.getRemoteHost()!=null;
        data.setBrowserInfo(getRemoteId(request));
        return SaResult.ok().setData(captchaService.get(data));
    }

    @PostMapping("/captcha/check") // 进行校验
    public SaResult check(CaptchaVO data, HttpServletRequest request) {
        data.setBrowserInfo(getRemoteId(request));
        return SaResult.ok().setData(captchaService.check(data));
    }

    public static final String getRemoteId(HttpServletRequest request) {
        String xfwd = request.getHeader("X-Forwarded-For");
        String ip = getRemoteIpFromXfwd(xfwd);
        String ua = request.getHeader("user-agent");
        if (StringUtils.isNotBlank(ip)) {
            return ip + ua;
        }
        return request.getRemoteAddr() + ua;
    }

    private static String getRemoteIpFromXfwd(String xfwd) {
        if (StringUtils.isNotBlank(xfwd)) {
            String[] ipList = xfwd.split(",");
            return StringUtils.trim(ipList[0]);
        }
        return null;
    }

}
