package cn.tecgui.sso.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @SaIgnore
    @GetMapping("/")
    public String index(){
        return "index";
    }

    @SaCheckLogin
    @GetMapping("/servers")
    public String servers(){
        if(!StpUtil.isLogin()){
            return "redirect:/login";
        }else{
            return "servers";
        }
    }
}
