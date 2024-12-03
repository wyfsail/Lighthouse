package cn.tecgui.bigdata;

import com.dtflys.forest.springboot.annotation.ForestScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@Configuration
@ForestScan(basePackages = "cn.tecgui.bigdata")
public class BigdataApplication {

    public static void main(String[] args) {

        SpringApplication.run(BigdataApplication.class, args);
    }
}
