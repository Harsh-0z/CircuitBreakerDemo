package com.harsh.billingservicems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BillingServiceMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceMsApplication.class, args);
    }

}
