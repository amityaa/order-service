# Order Service

Order Service is a learning project for Docker, PostgreSQL, AWS, and later Kafka. It currently contains a Spring Boot web application with Spring MVC, an Actuator health endpoint, and a smoke test that loads the Spring context. Infrastructure integrations are planned.

## Prerequisites

- JDK 21 is installed for local development. The `pom.xml` targets Java 17, which JDK 21 can compile for and run.
- Use IntelliJ IDEA to import and run the Maven project. For terminal commands, use a Maven installation with `mvn` on your PATH. The checkout has Maven Wrapper settings but no launcher scripts.

## Build and test

Run these commands from the repository root.

| Command | Purpose |
| --- | --- |
| `mvn test` | Run the Spring context smoke test. |
| `mvn package` | Run tests and build the executable JAR. |

## Run from IntelliJ

1. Open the repository as a Maven project and select JDK 21 as the project SDK.
2. Open `OrderServiceApplication.java` and run its `main` method from the gutter.
3. Open <http://localhost:8080/actuator/health>. With the default settings and a healthy application, expect HTTP `200 OK` and `{"status":"UP"}`.

You can also start the application from the repository root with `mvn spring-boot:run`.
