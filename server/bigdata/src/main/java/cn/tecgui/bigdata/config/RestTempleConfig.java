package cn.tecgui.bigdata.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTempleConfig {

    /**
     * 创建并返回一个新的RestTemplate实例。
     * @return 新的RestTemplate实例。
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
