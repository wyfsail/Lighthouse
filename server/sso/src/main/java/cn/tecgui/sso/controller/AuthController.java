package cn.tecgui.sso.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.sso.processor.SaSsoServerProcessor;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.sso.domain.SysClient;
import cn.tecgui.sso.domain.SysUser;
import cn.tecgui.sso.service.SysClientService;
import cn.tecgui.sso.service.SysUserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final SysUserService sysUserService;
    private final SysClientService sysClientService;

    public AuthController(SysUserService sysUserService, SysClientService sysClientService) {
        this.sysUserService = sysUserService;
        this.sysClientService = sysClientService;
    }

    @SaIgnore
    @PostMapping("/sign")
    public SaResult sign(String name, String pwd) {
        SysUser sysUser=new SysUser(name,pwd);
        if(sysUserService.insertUser(sysUser)){
            return SaResult.get(200,"注册成功",null);
        }else{
            return SaResult.get(500,"注册失败",null);
        }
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
}
