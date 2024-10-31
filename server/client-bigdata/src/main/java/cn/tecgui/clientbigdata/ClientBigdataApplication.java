package cn.tecgui.clientbigdata;

import org.dromara.x.file.storage.spring.EnableFileStorage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableFileStorage
@SpringBootApplication
public class ClientBigdataApplication {

    public static void main(String[] args) {

        SpringApplication.run(ClientBigdataApplication.class, args);
    }
}
