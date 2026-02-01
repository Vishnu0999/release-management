# Release Management System

A Spring Boot–based backend application to manage applications, releases, and deployments.  
This project simulates a real-world release management workflow used in enterprise systems.

---

## Features

- Create and manage applications with unique names
- Create releases for applications with version control
- Deploy releases to multiple environments (DEV, QA, UAT, PROD)
- Update deployment status (PENDING, IN_PROGRESS, SUCCESS, FAILED, ROLLED_BACK)
- RESTful APIs following proper HTTP standards
- Global exception handling with meaningful error messages
- Unit testing for core service logic

---

## Tech Stack

- Language: Java 17
- Frameworks: Spring Boot, Spring MVC, Spring Data JPA
- ORM: Hibernate
- Database: H2 (file-based)
- Build Tool: Maven
- Testing: JUnit 5, Mockito
- Version Control: Git
- IDE: IntelliJ IDEA

---

## Project Architecture

The application follows a layered architecture:

Controller → Service → Repository → Database

- Controller Layer: Handles REST API requests and responses
- Service Layer: Contains business logic and validations
- Repository Layer: Manages database operations using Spring Data JPA
- DTOs: Used to separate API models from persistence entities

---

## Domain Model

- Application
  - id, name, description, createdAt
- Release
  - id, version, status, releaseNotes, application
- Deployment
  - id, environment, status, deployedBy, deployedAt, release

---

## API Endpoints (Sample)

### Applications
- POST /api/applications
- GET /api/applications/{id}
- GET /api/applications/{id}/releases

### Releases
- POST /api/applications/{appId}/releases
- GET /api/releases/{id}

### Deployments
- POST /api/releases/{releaseId}/deployments
- PATCH /api/deployments/{id}/status

---

## Testing

- Unit test implemented for ApplicationService using JUnit 5 and Mockito
- Repository dependencies are mocked to validate business logic
- Focused on correctness of core functionality

---

## Database Configuration

- Uses H2 file-based database
- Schema managed automatically using Hibernate
- H2 Console enabled for debugging

H2 Console URL:
http://localhost:8080/h2-console

---

## How to Run the Project

### Prerequisites
- Java 17+
- Maven

### Steps

git clone https://github.com/Vishnu0999/release-management.git  
cd release-management  
mvn spring-boot:run  

Application will start at:
http://localhost:8080

---

## Future Enhancements

- Add Spring Security with JWT authentication
- Role-based access control
- Migrate to MySQL or PostgreSQL
- Add CI/CD using GitHub Actions
- Increase unit and integration test coverage

---

## Author

Vishnu Vardhan  
Java Backend Developer  
GitHub: https://github.com/Vishnu0999
