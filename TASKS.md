# Tasks

## Current milestone

 Map the existing orders table with JPA and implement order persistence.

## Local links

- [Swagger UI](http://localhost:8080/swagger-ui/index.html)

## Completed

- Repository inspection.
- Windows 11, IntelliJ, and JDK 21 setup.
- Docker installation, verified by the user with `hello-world`.
- `AGENTS.md` creation.
- `TASKS.md` creation.
- `README.md` creation.
- Local PostgreSQL configuration with Docker Compose, a persistent volume, a health check, and local credentials excluded from Git.
- Spring Boot connection to PostgreSQL using the JDBC starter and PostgreSQL driver, with credentials supplied through the local IntelliJ run configuration.
- The existing context smoke test excludes datasource auto-configuration. Database connectivity is verified through Actuator.
- Flyway and its PostgreSQL support dependencies added.
- Spring Data JPA configured with `spring.jpa.hibernate.ddl-auto=validate`.
- Mapped the existing `orders` table as the `Order` JPA entity.
- Added a Spring Data JPA repository for `Order` with a UUID ID type.
- Added an opt-in PostgreSQL integration test for saving and retrieving an `Order` by UUID.
- Implemented `POST /orders` and added Swagger UI support.
- Implemented `GET /orders/{id}`.

### Manually verified by the project owner

- PostgreSQL starts through Docker Compose and reports healthy.
- A SQL query succeeds inside the PostgreSQL container.
- IntelliJ connects from Windows using the database credentials.
- A row in `persistence_check` survives `docker compose down` followed by `docker compose up -d`.
- Spring Boot Actuator reports the `db` component as `UP`.
- Flyway dependencies were added, and `V1__create_orders.sql` applied successfully.
- PostgreSQL contains the `orders` and `flyway_schema_history` tables.
- The application restarts successfully without reapplying V1.
- Hibernate initialized and the application started successfully.
- Hibernate initialized with the `Order` entity mapped and reported no schema validation errors.
- Spring found one JPA repository and the application started successfully.
- The PostgreSQL integration test passed in IntelliJ, verifying that an `Order` can be saved and retrieved by UUID.
- Verified `POST /orders` in Swagger UI and confirmed the created row in PostgreSQL.
- Verified that `GET /orders/{id}` returns the correct order in Swagger UI.

## Migration rule

Applied Flyway migrations must remain unchanged. Make future schema changes in a new versioned migration.
