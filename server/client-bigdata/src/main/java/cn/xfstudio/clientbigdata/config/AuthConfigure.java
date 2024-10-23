package cn.xfstudio.clientbigdata.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Sa-Token 配置类
 */
@Configuration
public class AuthConfigure implements WebMvcConfigurer {
//    /**
//     * 注册 [Sa-Token全局过滤器]
//     */
//    @Bean
//    public SaServletFilter getSaServletFilter() {
//        return new SaServletFilter()
//                .addInclude("/**")
//                .addExclude("/sso/*", "/favicon.ico", "/sso/*")   // 这里需要注意排除掉 /sso/* 相关请求不拦截，否则就会触发无限重定向
//                .setAuth(obj -> {
//                    if (!StpUtil.isLogin()) {
//                        String back = SaFoxUtil.joinParam(SaHolder.getRequest().getUrl(), SpringMVCUtil.getRequest().getQueryString());
//                        SaHolder.getResponse().redirect("/sso/login?back=" + SaFoxUtil.encodeUrl(back));
//                        SaRouter.back();
//                    }
//                });
//    }
}
