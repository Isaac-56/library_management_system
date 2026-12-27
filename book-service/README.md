# Book Service

## Overview

The Book Service manages the library catalog and book inventory
through REST APIs.

## Technologies

- Java 21
- Spring Boot 4.2.1
- Spring Data JPA
- Spring Web MVC
- Hibernate
- MySQL
- Jakarta Bean Validation
- Lombok
- Maven
- JUnit and Mockito

## Architecture

Client -> Controller -> Service -> Repository -> MySQL

## Components

| File | Responsibility |
|---|---|
| Book.java | JPA entity representing the books table |
| BookRequest.java | Validated request DTO |
| BookRepository.java | Database operations |
| BookService.java | Business logic and inventory management |
| BookController.java | REST API endpoints |
| BookServiceApplication.java | Application entry point |
| application.properties | Application and database configuration |
| BookServiceTest.java | Automated business logic tests |

## Design Decisions

| Technology | Reason | Alternative |
|---|---|---|
| Spring Boot | Simplified setup and configuration | Traditional Spring |
| JPA | Reduces repetitive SQL code | JDBC |
| MySQL | Persistent relational storage | PostgreSQL |
| REST | Simple HTTP communication | SOAP |
| Constructor injection | Explicit dependencies and easier testing | Field injection |
| DTO | Controls and validates client input | Direct entity input |
| Lombok | Reduces repetitive Java methods | Manual methods |
| Bean Validation | Automatic request validation | Manual validation |
| Environment variables | Protects database credentials | Hardcoded credentials |
| Mockito | Isolated business logic testing | Database-dependent testing |

## Database

Database: library_books_db

Table: books

Columns:

- id
- title
- author
- isbn
- category
- total_copies
- available_copies

## Business Rules

- ISBN must be unique.
- Required fields cannot be blank.
- Book quantities cannot be negative.
- New books have all copies available.
- Inventory updates preserve borrowed quantities.
- Books with borrowed copies cannot be deleted.
- Missing books return HTTP 404.

## REST API

Base URL: http://localhost:8101/books

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | /books | Create book | 201 |
| GET | /books | Retrieve all books | 200 |
| GET | /books/{id} | Retrieve book by ID | 200 |
| GET | /books/search?keyword=Clean | Search books | 200 |
| PUT | /books/{id} | Update book | 200 |
| DELETE | /books/{id} | Delete book | 204 |

## Running the Application

Prerequisites:

- Java 21
- MySQL running on port 3306
- Database named library_books_db

Create the database in MySQL:

    CREATE DATABASE IF NOT EXISTS library_books_db CHARACTER SET utf8mb4;

Configure DB_USERNAME and DB_PASSWORD as environment variables.

From the book-service directory, execute:

    .\mvnw.cmd spring-boot:run

Retrieve all books:

    Invoke-RestMethod http://localhost:8101/books

## Manual API Testing

Verified on December 27, 2026.

| Test | Result |
|---|---|
| Create book | 201 Created |
| Retrieve catalog | 200 OK |
| Retrieve book by ID | Passed |
| Search books | Passed |
| Update inventory | Passed |
| Duplicate ISBN | 409 Conflict |
| Invalid input | 400 Bad Request |
| Delete book | 204 No Content |
| Retrieve deleted book | 404 Not Found |

## Automated Testing

Run from the book-service directory:

    .\mvnw.cmd clean test

Verified results:

- Tests run: 10
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

## Current Status

Standalone Book Service is implemented and tested.

Integration with Loan Service, service discovery,
centralized configuration and monitoring will be completed
during later development stages.
