package cn.tecgui.bigdata;

import com.dtflys.forest.springboot.annotation.ForestScan;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

import java.security.Security;

@SpringBootApplication
@EnableAsync
@Configuration
@ForestScan(basePackages = "cn.tecgui.bigdata")
public class BigdataApplication {

    public static void main(String[] args) {
        // 添加 Bouncy Castle 安全提供者
        Security.addProvider(new BouncyCastleProvider());
        SpringApplication.run(BigdataApplication.class, args);
    }
}