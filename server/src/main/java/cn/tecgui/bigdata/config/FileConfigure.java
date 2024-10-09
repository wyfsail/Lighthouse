package cn.tecgui.bigdata.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author 陆林
 * @date 2024-10-9
 * @description 文件映射
 */
@Configuration
public class FileConfigure implements WebMvcConfigurer {
    @Value("${filePath.staticPath}")
    private String staticPath;
    @Value("${filePath.uploadPath}")
    private String uploadPath;
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(staticPath).addResourceLocations("file:"+uploadPath);
    }
}
