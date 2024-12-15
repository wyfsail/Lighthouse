package cn.tecgui.bigdata.config;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.filter.SaServletFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * [Sa-Token 权限认证] 配置类
 */
@Configuration
@Slf4j
public class SecurityConfig {

    /**
     * 注入SaServletFilter实例。
     *
     * @return 返回一个配置了认证、异常处理和前置函数的SaServletFilter实例。
     */
    @Bean
    public SaServletFilter getSaServletFilter() {
        return new SaServletFilter()
                .addInclude("/**")
                .addExclude("/sso/*")
                .addExclude("/favicon.ico")
                .addExclude("/doc.html")
                .addExclude("/static/**")
                .addExclude("/swagger-ui.html")
                .addExclude("/swagger-ui/*")
                .addExclude("/swagger-resources/**")
                .addExclude("/webjars/**")
                .addExclude("/v3/api-docs/**")
                .addExclude("/sys/webTrack/put")
                .addExclude("/sys/key/put")
                .addExclude("/ai/data/doubao")
//                 认证函数: 每次请求执行
                .setAuth(obj -> {
                    log.info("---------- 进入Sa-Token全局处理 -----------");
                    SaRouter.match("/**", "/sso/login", StpUtil::checkLogin);
                })

                // 异常处理函数：每次认证函数发生异常时执行此函数
                .setError(e -> {
                    log.error("---------- 进入Sa-Token异常处理 -----------");
                    log.error(e.getMessage());
                    return SaResult.error(e.getMessage());
                })

                // 前置函数：在每次认证函数之前执行（BeforeAuth 不受 includeList 与 excludeList 的限制，所有请求都会进入）
                .setBeforeAuth(r -> {
                    // ---------- 设置一些安全响应头 ----------
                    SaHolder.getResponse()
                            .setServer("tecgui-bigdata")
                            // 是否可以在iframe显示视图： DENY=不可以 | SAMEORIGIN=同域下可以 | ALLOW-FROM uri=指定域名下可以
                            .setHeader("X-Frame-Options", "SAMEORIGIN")
                            // 是否启用浏览器默认XSS防护： 0=禁用 | 1=启用 | 1; mode=block 启用, 并在检查到XSS攻击时，停止渲染页面
                            .setHeader("X-XSS-Protection", "1; mode=block")
                            // 禁用浏览器内容嗅探
                            .setHeader("X-Content-Type-Options", "nosniff");
                });
    }

}
