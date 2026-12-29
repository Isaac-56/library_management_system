# Mini Library Management System

## Overview

A microservices-based library management system developed
as an Enterprise Application Development final project.

The project applies technologies and architectural concepts
practiced throughout the course.

## Business Services

| Service | Port | Responsibility | Status |
|---|---|---|---|
| [Book Service](book-service/README.md) | 8101 | Catalog and inventory management | Implemented |
| [Member Service](member-service/README.md) | 8102 | Member management | Implemented |
| Loan Service | 8103 | Borrowing and returns | Planned |
| AI Assistant Service | 8104 | AI-assisted library queries | Planned |

## Infrastructure Services

| Service | Port | Responsibility | Status |
|---|---|---|---|
| API Gateway | 8080 | Central API entry point | Planned |
| Eureka Server | 8761 | Service registration and discovery | Planned |
| Config Server | 8888 | Centralized configuration | Planned |
| Spring Boot Admin | 9090 | Application monitoring | Planned |

The planned architecture includes four business services
and four infrastructure services.

## Technologies

Implemented:

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA and Hibernate
- MySQL
- Jakarta Bean Validation
- Constructor dependency injection
- Lombok
- Maven
- JUnit and Mockito

Planned:

- Spring Cloud
- Spring Boot Actuator
- Spring Boot Admin
- Spring AOP
- Spring AI and Ollama
- Simple web frontend

## Database Architecture

| Service | Database |
|---|---|
| Book Service | library_books_db |
| Member Service | library_members_db |
| Loan Service | library_loans_db (planned) |

Database-per-service architecture is used to maintain
independent data ownership.

Database credentials are provided through environment variables
and are not stored in source code.

## Development Progress

### Day 1 - December 27, 2026

- Initialized the project repository.
- Implemented Book Service.
- Configured MySQL persistence.
- Implemented entity, repository, DTO and service layers.
- Implemented CRUD and search REST endpoints.
- Verified manual API operations.
- Passed 10 automated tests.
- Documented Book Service architecture and design decisions.

### Day 2 - December 29, 2026

- Initialized Member Service.
- Configured an independent MySQL database.
- Implemented member entity and repository.
- Implemented DTO and business logic.
- Implemented registration, retrieval, search and update endpoints.
- Implemented membership activation and deactivation.
- Verified 10 manual API test scenarios.
- Passed 11 automated tests.
- Documented Member Service architecture and design decisions.

## Automated Testing Summary

| Service | Tests | Failures | Errors |
|---|---|---|---|
| Book Service | 10 | 0 | 0 |
| Member Service | 11 | 0 | 0 |
| Total | 21 | 0 | 0 |

Services are currently tested independently.
Full system integration testing is planned for later stages.

## Development Roadmap

| Milestone | Status |
|---|---|
| Day 1 - Book Service | Completed |
| Day 2 - Member Service | Completed |
| Day 3 - Loan Service | Planned |
| Day 4 - Spring Cloud Infrastructure | Planned |
| Day 5 - Spring AI and Ollama | Planned |
| Day 6 - Monitoring, AOP and Frontend | Planned |
| Day 7 - Integration Testing and Demo | Planned |

## Development Approach

The project is developed incrementally using descriptive
Git commit messages, manual API verification, automated
testing and service-level documentation.
