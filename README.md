# WatchCart

Java backend for a watch commercial website. Built with **Spring Boot 3**, **MySQL**, and REST APIs for catalog browsing, categories, and orders.

## Features

- Watch catalog (CRUD, search, featured, filter by category)
- Categories management
- Order placement with stock validation
- MySQL persistence via Spring Data JPA
- All logs (including exceptions) written to `logs/watchcart.log` (with daily rotation)

## Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8+

## Database setup

1. Start MySQL and create the database (optional — JPA can create it automatically):

```sql
CREATE DATABASE watchcart CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Update credentials in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    username: root
    password: your_password
```

Or copy `application-example.yml` to `application-local.yml` and run with profile `local`.

Manual schema is available in `src/main/resources/schema.sql`.

## Run the application

```bash
mvn spring-boot:run
```

API base URL: `http://localhost:8080`

Sample data is loaded automatically on first startup when the database is empty.

## API endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/health` | Health check |
| GET | `/api/categories` | List categories |
| POST | `/api/categories` | Create category |
| GET | `/api/watches` | List watches (`?search=`, `?categoryId=`, `?featured=true`) |
| GET | `/api/watches/{id}` | Get watch by id |
| POST | `/api/watches` | Create watch |
| PUT | `/api/watches/{id}` | Update watch |
| DELETE | `/api/watches/{id}` | Delete watch |
| GET | `/api/orders` | List orders (`?email=` optional) |
| POST | `/api/orders` | Place order |
| PUT | `/api/orders/{id}/status?status=CONFIRMED` | Update order status |

## Example: place an order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d "{\"customerName\":\"John Doe\",\"customerEmail\":\"john@example.com\",\"address\":\"123 Main St\",\"items\":[{\"watchId\":1,\"quantity\":1}]}"
```

## Exception logging

All application and exception logs are written to a single file:

- `logs/watchcart.log` — includes full stack traces for unhandled exceptions (30-day rotation)

Log configuration: `src/main/resources/logback-spring.xml`

## Project structure

```
src/main/java/com/watchcart/
├── config/          # CORS, seed data
├── controller/      # REST APIs
├── dto/             # Request/response models
├── entity/          # JPA entities
├── exception/       # Custom exceptions + global handler
├── mapper/          # Entity ↔ DTO mapping
├── repository/      # Spring Data JPA
└── service/         # Business logic
```
