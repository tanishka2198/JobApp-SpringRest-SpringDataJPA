# JobApp-SpringRest-SpringDataJPA
# JobApp – Spring Boot REST API

A RESTful job-portal backend built with **Spring Boot**, **Spring Data JPA** and an in-memory **H2** database. It exposes endpoints to create, read, update, delete and search job postings, and ships with a one-click endpoint to seed sample data.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [Data Model](#data-model)
- [API Reference](#api-reference)
- [Testing with Postman](#testing-with-postman)
- [H2 Console](#h2-console)
- [Known Limitations & Improvements](#known-limitations--improvements)
- [Contributing](#contributing)
- [License](#license)

---

## Features

- Full CRUD operations for job postings
- Keyword search across job profile and description (case-insensitive)
- Seed endpoint to load sample job data
- Layered architecture (Controller → Service → Repository)
- Zero-setup persistence using the H2 in-memory database
- Built-in H2 web console for inspecting data
- Reduced boilerplate with Lombok

## Tech Stack

| Layer        | Technology                      |
|--------------|---------------------------------|
| Language     | Java 17+                        |
| Framework    | Spring Boot (Spring Web)        |
| Persistence  | Spring Data JPA / Hibernate     |
| Database     | H2 (in-memory)                  |
| Utilities    | Lombok                          |
| Build Tool   | Maven or Gradle                 |

> Note: the project uses `jakarta.persistence`, so it requires **Spring Boot 3.x** and **Java 17 or later**.

## Project Structure

```
src/main/java/com/JobApp
├── JobAppSpringRestSpringDataJpaApplication.java   # Application entry point
├── controller
│   └── JobRestController.java                      # REST endpoints
├── service
│   └── JobService.java                             # Business logic
├── repository
│   └── JobRepo.java                                # Spring Data JPA repository
└── entity
    └── JobPost.java                                # JPA entity

src/main/resources
└── application.properties                          # App & H2 configuration
```

## Prerequisites

- JDK 17 or higher
- Maven 3.8+ (or Gradle) – or use the project wrapper if included
- An IDE with Lombok support (IntelliJ IDEA, Eclipse, VS Code)

## Getting Started

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd <project-folder>
```

### 2. Build and run

```bash
# Maven
./mvnw spring-boot:run

# or Gradle
./gradlew bootRun
```

The application starts at **http://localhost:8080**.

### 3. Load sample data (one time)

In Postman, send a `GET` request to:

```
http://localhost:8080/load
```

This inserts five sample job postings. Run it only once per application start, since the H2 database is wiped on every restart.

## Configuration

Defined in `src/main/resources/application.properties`:

| Property                          | Value                    | Description                              |
|-----------------------------------|--------------------------|------------------------------------------|
| `spring.application.name`         | `JobApp-SpringRest-SpringDataJPA` | Application name              |
| `spring.h2.console.enabled`       | `true`                   | Enables the H2 web console               |
| `spring.h2.console.path`          | `/h2-console`            | Console URL path                         |
| `spring.datasource.url`           | `jdbc:h2:mem:testdb`     | In-memory database URL                   |
| `spring.datasource.username`      | `sa`                     | Database user                            |
| `spring.datasource.password`      | *(empty)*                | Database password                        |
| `spring.jpa.hibernate.ddl-auto`   | `update`                 | Auto create/update tables                |
| `spring.jpa.show-sql`             | `true`                   | Log generated SQL                        |

## Data Model

**JobPost**

| Field            | Type           | Description                         |
|------------------|----------------|-------------------------------------|
| `postId`         | `int`          | Primary key (assigned manually)     |
| `postProfile`    | `String`       | Job title / profile                 |
| `postDesc`       | `String`       | Job description                     |
| `reqExperience`  | `Integer`      | Required experience in years        |
| `postTechStack`  | `List<String>` | Required technologies / skills      |

Example JSON:

```json
{
  "postId": 1,
  "postProfile": "Software Engineer",
  "postDesc": "Tech- Exciting opportunity for a skilled software engineer.",
  "reqExperience": 3,
  "postTechStack": ["Java", "Spring", "SQL"]
}
```

## API Reference

| Method   | Endpoint                          | Description                          | Request Body | Response            |
|----------|-----------------------------------|--------------------------------------|--------------|---------------------|
| `GET`    | `/jobPosts`                       | Retrieve all job posts               | –            | `List<JobPost>`     |
| `GET`    | `/jobPosts/{postId}`              | Retrieve a job post by ID            | –            | `JobPost`           |
| `POST`   | `/jobPost`                        | Create a new job post                | `JobPost`    | Created `JobPost`   |
| `PUT`    | `/jobPost`                        | Update an existing job post          | `JobPost`    | Updated `JobPost`   |
| `DELETE` | `/jobPost/{postId}`               | Delete a job post by ID              | –            | `"Deleted"`         |
| `GET`    | `/jobPosts/keyword/{keyword}`     | Search by keyword                    | –            | `List<JobPost>`     |
| `GET`    | `/load`                           | Seed the database with sample data   | –            | `"success"`         |

## Testing with Postman

All endpoints can be tested in [Postman](https://www.postman.com/). For requests with a body, go to **Body → raw → JSON** and Postman will set the `Content-Type: application/json` header automatically.

**1. Load sample data (run once)**

| Method | URL |
|--------|-----|
| `GET`  | `http://localhost:8080/load` |

**2. Get all jobs**

| Method | URL |
|--------|-----|
| `GET`  | `http://localhost:8080/jobPosts` |

**3. Get a job by ID**

| Method | URL |
|--------|-----|
| `GET`  | `http://localhost:8080/jobPosts/1` |

**4. Create a job**

| Method | URL |
|--------|-----|
| `POST` | `http://localhost:8080/jobPost` |

Body (raw → JSON):
```json
{
  "postId": 6,
  "postProfile": "DevOps Engineer",
  "postDesc": "Tech- Automate and scale our deployment pipelines.",
  "reqExperience": 4,
  "postTechStack": ["Docker", "Kubernetes", "AWS"]
}
```

**5. Update a job**

| Method | URL |
|--------|-----|
| `PUT`  | `http://localhost:8080/jobPost` |

Body (raw → JSON):
```json
{
  "postId": 6,
  "postProfile": "Senior DevOps Engineer",
  "postDesc": "Tech- Lead our deployment automation efforts.",
  "reqExperience": 6,
  "postTechStack": ["Docker", "Kubernetes", "Terraform"]
}
```

**6. Delete a job**

| Method   | URL |
|----------|-----|
| `DELETE` | `http://localhost:8080/jobPost/6` |

**7. Search by keyword**

| Method | URL |
|--------|-----|
| `GET`  | `http://localhost:8080/jobPosts/keyword/engineer` |

## H2 Console

With the app running, open **http://localhost:8080/h2-console** and use:

- **JDBC URL:** `jdbc:h2:mem:testdb`
- **User Name:** `sa`
- **Password:** *(leave blank)*

## Known Limitations & Improvements

This project is a learning/demo application. Suggested enhancements for production use:

- **Persistent database** – replace H2 with PostgreSQL or MySQL
- **Auto-generated IDs** – use `@GeneratedValue` instead of manually assigned `postId`
- **Tech stack mapping** – annotate `postTechStack` with `@ElementCollection` for reliable persistence of the list
- **Search accuracy** – the repository method applies `IgnoreCase` only to the second condition; use `findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase`
- **Proper HTTP semantics** – return `404 Not Found` for missing jobs and `201 Created` / `204 No Content` where appropriate using `ResponseEntity`
- **Input validation** – add Bean Validation (`@Valid`, `@NotBlank`, etc.)
- **Seed endpoint** – convert `/load` to a `CommandLineRunner` or `data.sql` instead of an HTTP endpoint
- **Cleanup** – remove the unnecessary `@Component` annotation on the entity
- **API docs & testing** – add Swagger/OpenAPI (springdoc) and unit/integration tests
- **Security** – add authentication and authorization (Spring Security)
