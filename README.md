# Product Service

Spring Boot REST microservice with H2 in-memory database and Swagger (Springdoc OpenAPI).

## Features
- CRUD endpoints for products
- H2 in-memory database with console
- Swagger UI for API docs

## Tech Stack
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Springdoc OpenAPI UI

## How to Run
1. Build and run with Maven:
   - macOS/Linux: `./mvnw spring-boot:run`
   - Windows: `mvnw.cmd spring-boot:run`
2. Swagger UI: http://localhost:8080/swagger-ui.html
3. H2 Console: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:productdb`
   - User: `sa`
   - Password: (empty)

## Endpoints
- `POST /products`
- `GET /products`
- `GET /products/{id}`
- `DELETE /products/{id}`

## Project Structure
- controllers
- modals
- repos
- service

## Notes
- For create requests, omit `id` or use `id: 0`; the service will ignore non-positive IDs.
