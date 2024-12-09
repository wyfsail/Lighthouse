package cn.tecgui.sso.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    /**
     * 获取首页。
     *
     * @return 返回首页的字符串标识。
     */
    @SaIgnore
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /**
     * 获取服务页面。
     *
     * @return 如果用户已登录，返回"servers"；否则重定向到登录页面。
     */
    @SaCheckLogin
    @GetMapping("/servers")
    public String servers() {
        if (!StpUtil.isLogin()) {
            return "redirect:/login";
        } else {
            return "servers";
        }
    }
}
