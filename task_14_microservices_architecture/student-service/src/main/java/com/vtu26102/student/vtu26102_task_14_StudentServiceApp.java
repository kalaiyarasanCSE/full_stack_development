// Task 14: Microservices Architecture | Aim: Student microservice entry point
package com.vtu26102.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class vtu26102_task_14_StudentServiceApp {
    public static void main(String[] args) {
        SpringApplication.run(vtu26102_task_14_StudentServiceApp.class, args);
    }
}
