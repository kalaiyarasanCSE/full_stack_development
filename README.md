# VTU Lab Project - Complete 24 Tasks
**Student ID:** VTU26102

## Task Index

| # | Task | Technology | Port |
|---|------|-----------|------|
| 1 | Student Registration & Data Storage | HTML/CSS/JS + Node.js + MySQL | 3000 |
| 2 | Data Retrieval & Sorting Dashboard | HTML/CSS/JS + Node.js + MySQL | 3001 |
| 3 | Login System with Validation | HTML/CSS/JS + Node.js + bcrypt + JWT | 3002 |
| 4 | Order Management using Joins | HTML/CSS/JS + Node.js + MySQL JOINs | - |
| 5 | Transaction-Based Payment Simulation | HTML/CSS/JS + MySQL Transactions | - |
| 6 | Automated Logging using Triggers & Views | MySQL Triggers + Views | - |
| 7 | Interactive Web Form with Events & Functions | HTML/CSS/JS DOM Events | - |
| 8 | Spring Core Employee Management | Spring Core IoC/DI | - |
| 9 | Spring MVC Employee Details | Spring MVC + Thymeleaf | 8080 |
| 10 | Student CRUD using Spring Boot | Spring Boot + JPA + MySQL | 8080 |
| 11 | Spring Data JPA | Spring Data JPA + Custom Queries | 8081 |
| 12 | RESTful Product API | Spring Boot REST API | 8082 |
| 13 | Exception Handling & Validation | @ControllerAdvice + Bean Validation | - |
| 14 | Microservices Architecture | Spring Boot Microservices + Eureka | 8091/8092 |
| 15 | Eureka Service Discovery | Spring Cloud Netflix Eureka | 8761 |
| 16 | API Gateway + Load Balancing | Spring Cloud Gateway | 8080 |
| 17 | Inter-service REST Communication | RestTemplate + Load Balancer | 8093 |
| 18 | Unit Testing | JUnit 5 + Mockito | - |
| 19 | Git Repository Operations | Git CLI | - |
| 20 | Git Branching & Merge Conflict | Git Branching | - |
| 21 | CI/CD Pipeline | Jenkins + GitHub Actions + Docker | - |
| 22 | Cloud Providers Comparison | Documentation | - |
| 23 | Prompt Engineering | Documentation + Examples | - |
| 24 | Vibe Coding Cloud Feature | AWS SAM + Lambda + DynamoDB | - |

## Prerequisites
- Java 17+, Maven 3.8+
- Node.js 18+, npm
- MySQL 8.0+
- Docker
- Git

## Quick Start

### Web Tasks (1-7)
```bash
cd task_X_name
npm install
node vtu26102_task_X_backend.js
# Open index.html in browser
```

### Spring Boot Tasks (10-13)
```bash
cd task_X_name
mvn spring-boot:run
```

### Microservices (14-17) - Start in order
```bash
# 1. Start Eureka Server
cd task_15_eureka_service_discovery/eureka-server && mvn spring-boot:run

# 2. Start microservices
cd task_14_microservices_architecture/student-service && mvn spring-boot:run
cd task_14_microservices_architecture/course-service && mvn spring-boot:run

# 3. Start API Gateway
cd task_16_api_gateway/api-gateway && mvn spring-boot:run
```
