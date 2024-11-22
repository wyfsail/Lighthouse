package cn.tecgui.bigdata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class BigdataApplication {

    public static void main(String[] args) {

        SpringApplication.run(BigdataApplication.class, args);
    }
}
