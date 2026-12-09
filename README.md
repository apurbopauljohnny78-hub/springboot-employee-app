
# Employee Management System

## Project Overview

A Spring Boot Employee Management web application
demonstrating an end-to-end DevSecOps CI/CD pipeline
using GitHub Actions and AWS EC2.

## Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 21 |
| Framework | Spring Boot |
| Build Tool | Maven |
| Unit Testing | JUnit 5 |
| Frontend | HTML, CSS, JavaScript |
| Backend | REST API |
| Security Scanning | GitHub CodeQL |
| CI/CD | GitHub Actions |
| Packaging | WAR |
| Application Server | Apache Tomcat 10.1 |
| Cloud Provider | AWS |
| Compute | Amazon EC2 |
| Operating System | Ubuntu 24.04 LTS |
| Monitoring | Spring Boot Actuator |

## Application Features

- View employee records
- Add new employees
- Update employees through REST API
- Delete employees
- Application health monitoring
- Automated unit testing
- Static application security testing
- Automated build and deployment

## Application Architecture

Browser
    |
Apache Tomcat
    |
Spring Boot Controller
    |
Service Layer
    |
Employee Model
    |
In-Memory Storage

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/employees | List employees |
| GET | /api/employees/{id} | Get employee |
| POST | /api/employees | Add employee |
| PUT | /api/employees/{id} | Update employee |
| DELETE | /api/employees/{id} | Delete employee |
| GET | /actuator/health | Application health |

## CI/CD Pipeline

The planned GitHub Actions pipeline includes:

1. Git Checkout
2. Java Environment Setup
3. CodeQL Initialization
4. Maven Compilation
5. JUnit Testing
6. CodeQL Security Analysis
7. WAR Artifact Generation
8. Artifact Upload
9. Deployment to AWS EC2
10. Application Health Verification

## Build Commands

Compile:

    mvn clean compile

Execute Unit Tests:

    mvn test

Generate WAR Artifact:

    mvn package -DskipTests

## Build Artifact

    target/employee-app.war

## Application URL

After deployment:

    http://EC2-PUBLIC-IP:8080/employee-app/

## Health Check

    http://EC2-PUBLIC-IP:8080/employee-app/actuator/health

## Security Controls

- GitHub CodeQL static security analysis
- GitHub Actions Secrets
- Restricted AWS Security Groups
- SSH-based deployment
- Sensitive file exclusion using .gitignore

## Current Limitations

- In-memory data storage
- No persistent database
- No user authentication
- Intended for learning and demonstration
- Not suitable for public production deployment

## Author

Apurba Das

## Project Version

1.0.0
