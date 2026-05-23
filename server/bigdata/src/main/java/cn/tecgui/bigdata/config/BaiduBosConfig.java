package cn.tecgui.bigdata.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Baidu BOS配置类
 */
@Component
@ConfigurationProperties(prefix = "baidu.bos")
@Data
public class BaiduBosConfig {
    
    /**
     * Access Key ID
     */
    private String accessKey;
    
    /**
     * Secret Access Key
     */
    private String secretKey;
    
    /**
     * 服务端点
     */
    private String endpoint;
    
    /**
     * 存储桶名称
     */
    private String bucketName;
}






