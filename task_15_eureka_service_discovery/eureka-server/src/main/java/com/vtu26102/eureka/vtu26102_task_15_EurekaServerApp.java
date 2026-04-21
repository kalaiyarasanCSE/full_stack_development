// Task 15: Eureka Service Discovery | Aim: Start Eureka server for service registry
package com.vtu26102.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class vtu26102_task_15_EurekaServerApp {
    public static void main(String[] args) {
        SpringApplication.run(vtu26102_task_15_EurekaServerApp.class, args);
    }
}
