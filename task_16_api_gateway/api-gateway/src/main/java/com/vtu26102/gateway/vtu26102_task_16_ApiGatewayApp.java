// Task 16: API Gateway + Load Balancing | Aim: API Gateway entry point
package com.vtu26102.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class vtu26102_task_16_ApiGatewayApp {
    public static void main(String[] args) {
        SpringApplication.run(vtu26102_task_16_ApiGatewayApp.class, args);
    }
}
