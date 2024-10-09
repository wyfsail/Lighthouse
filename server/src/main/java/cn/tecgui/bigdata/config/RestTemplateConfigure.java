package cn.tecgui.bigdata.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * @author lulin
 * @date 2024-12-9
 * @description  restTemplate 配置类
 */
@Configuration
public class RestTemplateConfigure {
    /**
     * @author lulin
     * @date 2024-12-9
     * @description  restTemplate 统一管理
     */
    @Bean
    public RestTemplate restTemplate(ClientHttpRequestFactory factory) {
        return new RestTemplate(factory);
    }
    /**
     * @author lulin
     * @date 2024-12-9
     * @description  restTemplate 配置
     */
    @Bean
    public ClientHttpRequestFactory simpleClientHttpRequestFactory() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setReadTimeout(150000);
        factory.setConnectTimeout(150000);
        return factory;
    }
}
