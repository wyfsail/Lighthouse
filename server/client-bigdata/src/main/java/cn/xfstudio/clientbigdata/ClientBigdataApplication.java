package cn.xfstudio.clientbigdata;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.context.SaTokenContext;
import cn.dev33.satoken.spring.SaTokenContextForSpring;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientBigdataApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientBigdataApplication.class, args);
    }
}
