# Tasks

## Current milestone

Run PostgreSQL locally through Docker Compose, with Spring Boot running separately from IntelliJ. PostgreSQL is not yet connected to Spring Boot.

## Completed

- Repository inspection.
- Windows 11, IntelliJ, and JDK 21 setup.
- Docker installation, verified by the user with `hello-world`.
- `AGENTS.md` creation.
- `TASKS.md` creation.
- `README.md` creation.
- Local PostgreSQL configuration with Docker Compose, a persistent volume, a health check, and local credentials excluded from Git.

### Manually verified by the project owner

- PostgreSQL starts through Docker Compose and reports healthy.
- A SQL query succeeds inside the PostgreSQL container.
- IntelliJ connects from Windows using the database credentials.
- A row in `persistence_check` survives `docker compose down` followed by `docker compose up -d`.

## Next task

- Inspect the dependencies and propose the smallest change to connect Spring Boot to PostgreSQL. Stop after the proposal.
