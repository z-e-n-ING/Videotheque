#  Videotheque API

A RESTful API for managing a video library built with Spring Boot 4.x. It allows you to manage films, actors, and categories with full CRUD operations.

---

##  Tech Stack

- **Java 21**
- **Spring Boot 4.x**
- **Spring Data JPA**
- **Hibernate 7.x**
- **H2 In-Memory Database**
- **Spring Validation**
- **SpringDoc OpenAPI 3.x** (Swagger UI)
- **JUnit 5 + Mockito** (Testing)

---

##  Project Structure

```
src/
├── main/
│   ├── java/sma/videotheque/
│   │   ├── controller/       # REST Controllers
│   │   ├── model/            # JPA Entities
│   │   ├── repository/       # Spring Data JPA Repositories
│   │   ├── service/          # Business Logic
│   │   └── VideothequeApplication.java
│   └── resources/
│       ├── application.properties
│       ├── schema.sql        # Database schema
│       └── data.sql          # Sample data
└── test/
    └── java/sma/videotheque/
        ├── controller/       # Controller tests (MockMvc + Mockito)
        └── repository/       # Repository tests (SpringBootTest)
```

---

##  Data Model

### Entities

| Entity   | Fields                                              |
|----------|-----------------------------------------------------|
| Film     | id, title, description, year, duration, releaseDate, category, actors |
| Actor    | id, name, bio, films                                |
| Category | id, name, films                                     |

### Relationships

- `Film` ↔ `Actor` : Many-to-Many (join table: `film_actor`)
- `Film` → `Category` : Many-to-One
- `Category` → `Film` : One-to-Many

---

##  Getting Started

### Prerequisites

- Java 21+
- Maven

### Run the application

```bash
mvn spring-boot:run
```

The app will start on `http://localhost:8080`.

---

##  API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```

Raw OpenAPI JSON:

```
http://localhost:8080/v3/api-docs
```

---

##  API Endpoints

### Films

| Method | Endpoint              | Description                        |
|--------|-----------------------|------------------------------------|
| GET    | `/films`              | Get all films (supports `?search=`) |
| GET    | `/films/{id}`         | Get film by ID                     |
| GET    | `/films/{id}/actors`  | Get all actors of a film           |
| POST   | `/films`              | Add a new film                     |
| PUT    | `/films/{id}`         | Update a film                      |
| DELETE | `/films?id={id}`      | Delete a film                      |

### Actors

| Method | Endpoint               | Description                         |
|--------|------------------------|-------------------------------------|
| GET    | `/actors`              | Get all actors (supports `?search=`) |
| GET    | `/actors/{id}`         | Get actor by ID                     |
| POST   | `/actors`              | Add a new actor                     |
| PUT    | `/actors/{id}`         | Update an actor                     |
| DELETE | `/actors?id={id}`      | Delete an actor                     |

### Categories

| Method | Endpoint                    | Description                              |
|--------|-----------------------------|------------------------------------------|
| GET    | `/categories`               | Get all categories (supports `?search=`) |
| GET    | `/categories/{id}`          | Get category by ID                       |
| GET    | `/categories/{id}/films`    | Get all films in a category by ID        |
| GET    | `/categories/films?name=`   | Get all films in a category by name      |
| POST   | `/categories`               | Add a new category                       |
| PUT    | `/categories/{id}`          | Update a category                        |
| DELETE | `/categories?id={id}`       | Delete a category                        |

---

##  Database

The project uses an **H2 in-memory database** which is auto-populated on startup using `schema.sql` and `data.sql`.

The H2 console is available at:

```
http://localhost:8080/h2-console
```

| Setting  | Value                  |
|----------|------------------------|
| JDBC URL | `jdbc:h2:mem:testdb`   |
| Username | `sa`                   |
| Password | *(empty)*              |

---

##  Running Tests

```bash
mvn test
```

Tests are split into:
- **Controller tests** — use MockMvc and Mockito, no database required
- **Repository tests** — use a real H2 in-memory database via `@SpringBootTest`

---

##  Configuration

Key properties in `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=none
spring.jpa.defer-datasource-initialization=true
spring.h2.console.enabled=true
```

---

##  Notes

- Spring Boot 4.x is a very recent release. Some third-party libraries (like older versions of SpringDoc) may not yet be fully compatible.
- The database is **in-memory** — all data is lost on restart. For production use, switch to a persistent database like PostgreSQL or MySQL and set `spring.jpa.hibernate.ddl-auto=none`.

---

##  Author

**Zinedin** — Computer Science Student
