package cn.tecgui.sso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AuthApplication {
    private static ConfigurableApplicationContext context;

    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }
}
