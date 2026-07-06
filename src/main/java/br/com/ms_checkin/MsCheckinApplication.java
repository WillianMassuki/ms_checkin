package br.com.ms_checkin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsCheckinApplication {

     static void main(String[] args) {
        SpringApplication.run(MsCheckinApplication.class, args);
    }

}
