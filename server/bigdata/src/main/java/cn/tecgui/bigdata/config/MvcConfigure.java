package cn.tecgui.bigdata.config;

import cn.tecgui.bigdata.filter.EncryptionFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfigure implements WebMvcConfigurer {

//    /**
//     * 注册加密过滤器。
//     * @param encryptionFilter 需要注册的加密过滤器。
//     * @return 返回一个已经设置好过滤器、URL模式和顺序的FilterRegistrationBean对象。
//     */
//    @Bean
//    public FilterRegistrationBean<EncryptionFilter> encryptionFilterRegistration(EncryptionFilter encryptionFilter) {
//        FilterRegistrationBean<EncryptionFilter> registrationBean = new FilterRegistrationBean<>();
//        registrationBean.setFilter(encryptionFilter);
//        registrationBean.addUrlPatterns("/*"); // 根据需要调整URL模式
//        registrationBean.setOrder(100); // 设置过滤器的顺序
//        return registrationBean;
//    }
    /**
     * 添加资源处理器。
     * @param registry 资源处理器注册表。
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/doc.html").addResourceLocations("classpath:/META-INF/resources/");
        registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
    }
}

