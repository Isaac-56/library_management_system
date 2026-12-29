# Member Service

## Overview

The Member Service manages library member registration,
profile information, searching and membership status.

## Technologies

- Java 21
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA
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
| Member.java | JPA entity representing library members |
| MemberRequest.java | Validated request DTO |
| MemberRepository.java | Database access and search queries |
| MemberService.java | Member management business logic |
| MemberController.java | REST API endpoints |
| MemberServiceApplication.java | Application entry point |
| application.properties | Server and database configuration |
| MemberServiceTest.java | Automated business logic tests |

## Design Decisions

| Technology | Reason | Alternative |
|---|---|---|
| Spring Boot | Simplifies application configuration | Traditional Spring |
| Spring Data JPA | Reduces repetitive database operations | JDBC |
| MySQL | Persistent relational storage | PostgreSQL |
| Constructor injection | Explicit dependencies and testability | Field injection |
| DTO record | Concise and controlled request data | Regular DTO class |
| Bean Validation | Automatic request validation | Manual validation |
| LocalDate | Stores registration date without time | LocalDateTime |
| String phone number | Preserves leading zeros and country codes | Numeric storage |
| PATCH | Partial membership status updates | PUT |
| Deactivation | Preserves member and borrowing history | Permanent deletion |
| Mockito | Isolates business logic tests | Database-dependent testing |

## Database

Database: library_members_db

Table: members

| Column | Description |
|---|---|
| id | Auto-generated primary key |
| full_name | Member full name |
| email | Unique email address |
| phone | Contact number |
| active | Membership status |
| registered_at | Registration date |

## Business Rules

- Each member has a unique email address.
- Email addresses are normalized.
- Required fields cannot be blank.
- Email addresses must have a valid format.
- New members are active by default.
- Registration dates are assigned automatically.
- Profile updates preserve membership status and registration date.
- Members can be activated and deactivated.
- Member records are retained to preserve future borrowing history.
- Missing members return HTTP 404.

## REST API

Base URL: http://localhost:8102/members

| Method | Endpoint | Description |
|---|---|---|
| POST | /members | Register member |
| GET | /members | Retrieve all members |
| GET | /members/{id} | Retrieve member by ID |
| GET | /members/search?keyword=John | Search by name or email |
| PUT | /members/{id} | Update member information |
| PATCH | /members/{id}/activate | Activate member |
| PATCH | /members/{id}/deactivate | Deactivate member |

## Running the Application

Prerequisites:

- Java 21
- MySQL running on port 3306
- Database named library_members_db

Create the database:

    CREATE DATABASE IF NOT EXISTS library_members_db CHARACTER SET utf8mb4;

Configure DB_USERNAME and DB_PASSWORD environment variables
using your local database credentials.

From the member-service directory:

    .\mvnw.cmd spring-boot:run

Retrieve members:

    Invoke-RestMethod http://localhost:8102/members

## Manual API Testing

Verified on December 29, 2026.

| Test | Result |
|---|---|
| Registration | 201 Created |
| Retrieve all members | Passed |
| Retrieve by ID | Passed |
| Search members | Passed |
| Update member | Passed |
| Duplicate email | 409 Conflict |
| Invalid request | 400 Bad Request |
| Deactivate member | Passed |
| Activate member | Passed |
| Missing member | 404 Not Found |

Database persistence was verified using MySQL Workbench.

## Automated Testing

Run:

    .\mvnw.cmd clean test

Results:

- Business logic unit tests: 10
- Spring Boot context tests: 1
- Total tests: 11
- Failures: 0
- Errors: 0
- Skipped: 0

## Current Status

Standalone Member Service is implemented and tested.

Loan Service integration, service discovery, centralized
configuration and monitoring are planned for subsequent stages.

Membership deactivation will support borrowing eligibility
checks when Loan Service is implemented.
