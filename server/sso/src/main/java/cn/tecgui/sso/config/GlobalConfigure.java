package cn.tecgui.sso.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.jwt.StpLogicJwtForSimple;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpLogic;
import cn.dev33.satoken.stp.StpUtil;
import cn.tecgui.sso.domain.SysRoutes;
import cn.tecgui.sso.service.SysRoutesService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.ArrayList;
import java.util.List;

/**
 * Sa-Token 配置类
 */
@Configuration
public class GlobalConfigure implements WebMvcConfigurer {
    private final SysRoutesService sysRoutesService;

    public GlobalConfigure(SysRoutesService sysRoutesService) {
        this.sysRoutesService = sysRoutesService;
    }

    /**
     * 注册Sa-Token过滤器，自定义认证参数校验规则
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SaInterceptor(handle -> {
            SaRouter
                    .match("/**")
                    .notMatch("/file/**")
                    .notMatch("/qr/sse/**")
                    .notMatch(getExcludePaths())
                    .check(r -> StpUtil.checkLogin());
        })).addPathPatterns("/**");
    }

    private List<String> getExcludePaths() {
        List<SysRoutes> list = sysRoutesService.getAllRoutesList();
        List<String> excludePaths = new ArrayList<>();
        for (SysRoutes sysRoutes : list) {
            excludePaths.add(sysRoutes.getUrl());
        }
        return excludePaths;
    }

    @Bean
    public StpLogic getStpLogicJwt() {
        return new StpLogicJwtForSimple();
    }
}

