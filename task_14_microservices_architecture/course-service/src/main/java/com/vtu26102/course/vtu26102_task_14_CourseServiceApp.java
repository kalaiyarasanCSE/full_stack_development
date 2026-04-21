// Task 14: Microservices Architecture | Aim: Course microservice entry point
package com.vtu26102.course;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class vtu26102_task_14_CourseServiceApp {
    public static void main(String[] args) {
        SpringApplication.run(vtu26102_task_14_CourseServiceApp.class, args);
    }
}
