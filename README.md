## HOME BUDGET
HomeBudget is a backend application for managing personal finances. Users can track income and expenses and receive monthly budget reports.

The project focuses on building a clean, scalable backend architecture with secure authentication and production-like setup.

### Tech stack
- Java 21
- Gradle
- Spring Boot
- Spring Security
- JWT Authentication
- PostgreSQL
- CI/CD pipeline (GitHub Actions)
- Docker, Docker Compose
- JUnit 5, Mockito

### Architecture
`Controller → Service → Repository → Database`

- Controller – handles HTTP requests and responses
- Service – contains business logic
- Repository – communicates with the database
- DTO layer – separates API from domain model

This structure improves maintainability, testability and scalability.

### Run application
Run using environment variables 

```bash
DB_USERNAME=foo \
DB_PASSWORD=bar \
PROFILE=docker \
ENCRYPTOR=budget12 \
docker compose up --build
 ```

### Future Improvements
- Pagination and sorting for transactions
- Integration tests
- Swagger / OpenAPI documentation
- Frontend integration