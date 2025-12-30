package com.harsh.shoppinservicems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableDiscoveryClient
public class ShoppinServiceMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShoppinServiceMsApplication.class, args);
    }

}
