# Task 21: CI/CD Pipeline
**Aim:** Automate the build, test, and deployment process using Jenkins and GitHub Actions.

## Pipeline Stages
1. Checkout → Pull source code from Git
2. Build → Compile with Maven
3. Test → Run JUnit tests
4. Code Quality → SonarQube analysis
5. Docker Build → Create container image
6. Docker Push → Push to registry
7. Deploy → Run container on server

## Tools Used
- Jenkins (Jenkinsfile)
- GitHub Actions (.yml workflow)
- Maven (build tool)
- Docker (containerization)
- SonarQube (code quality)

## Setup
- Add `DOCKER_USERNAME` and `DOCKER_PASSWORD` as GitHub secrets
- Configure Jenkins with Docker and Maven plugins
