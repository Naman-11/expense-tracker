# Expense Tracker REST API

A complete backend project built with Spring Boot, PostgreSQL and JWT authentication. Includes features:
- User registration & login (JWT)
- Expense CRUD with categories
- Monthly and category summaries (analytics endpoints)
- Swagger UI (OpenAPI)
- Optional Redis caching (simple @Cacheable example)
- Dockerfile for containerization (optional)

## Quickstart (local Postgres)
1. Install PostgreSQL and create database `expense_tracker_db` or change `spring.datasource.url` in `application.properties`.
2. Update `spring.datasource.username` and `spring.datasource.password` if needed.
3. Build and run:
```bash
mvn clean package
mvn spring-boot:run
```
4. Swagger UI: http://localhost:8080/swagger-ui.html
5. Auth endpoints: `/api/auth/register`, `/api/auth/login`

## Docker (optional)
You can build the Docker image:
```bash
docker build -t expense-tracker:latest .
docker run -p 8080:8080 --env-file .env expense-tracker:latest
```
Provide DB connection via environment variables or run a Postgres container alongside.

## Notes
- The JWT secret in `application.properties` must be replaced for production use.
- Redis caching is optional; to enable, run a local Redis instance and uncomment Redis properties in `application.properties`.
