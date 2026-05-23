package cn.tecgui.bigdata.utils;

import cn.tecgui.bigdata.config.BaiduBosConfig;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.services.bos.BosClient;
import com.baidubce.services.bos.BosClientConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.InputStream;
import java.util.UUID;

@Component
@Slf4j
public class BaiduBosUtils {

    @Autowired
    private BaiduBosConfig bosConfig;

    private BosClient client;

    @PostConstruct
    public void init() {
        try {
            BosClientConfiguration config = new BosClientConfiguration();
            config.setCredentials(new DefaultBceCredentials(bosConfig.getAccessKey(), bosConfig.getSecretKey()));
            config.setEndpoint(bosConfig.getEndpoint());
            client = new BosClient(config);
            
            // Check if bucket exists, if not, try to create (might fail if no permission)
            boolean exists = client.doesBucketExist(bosConfig.getBucketName());
            if (!exists) {
                try {
                    client.createBucket(bosConfig.getBucketName());
                    log.info("Created bucket: {}", bosConfig.getBucketName());
                } catch (Exception e) {
                    log.warn("Failed to create bucket {}: {}", bosConfig.getBucketName(), e.getMessage());
                }
            }
        } catch (Exception e) {
            log.error("Failed to initialize Baidu BOS Client", e);
        }
    }

    /**
     * 上传文件到Baidu BOS
     * @param file 文件
     * @return 访问URL
     */
    public String uploadFile(MultipartFile file) {
        try {
            String originalFilename = file.getOriginalFilename();
            String suffix = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String fileName = UUID.randomUUID().toString() + suffix;
            
            InputStream inputStream = file.getInputStream();
            client.putObject(bosConfig.getBucketName(), fileName, inputStream);
            
            // Generate public URL
            // Format: https://<bucket>.<endpoint>/<key>
            String url = String.format("https://%s.%s/%s", 
                    bosConfig.getBucketName(), 
                    bosConfig.getEndpoint(), 
                    fileName);
            
            return url;
        } catch (Exception e) {
            log.error("Upload to BOS failed", e);
            throw new RuntimeException("Upload failed", e);
        }
    }
}
