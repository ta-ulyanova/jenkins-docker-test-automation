# Jenkins Docker Test Automation

REST API test automation project demonstrating CI integration with Jenkins and Docker.

## Tech Stack

Java 21 · Maven · JUnit 5 · REST Assured · Log4j 2 · Allure

## Prerequisites

- JDK 21+
- Test environment credentials configured as environment variables:
    - `SHAWARMA_USERNAME`
    - `SHAWARMA_PASSWORD`

## Running Tests

| Suite | Command |
|---|---|
| Smoke | `./mvnw clean test -Dgroups=smoke` |
| Regression | `./mvnw clean test -Dgroups=regression` |
| All tests | `./mvnw clean test` |

On Windows, use `.\mvnw.cmd` instead of `./mvnw`.

## Reporting

- JUnit reports — `target/surefire-reports`
- Allure results — `target/allure-results`
- Logs — `target/logs`

## CI Failure Demonstration

The full suite includes an intentionally failing test tagged `demo-failure`
to demonstrate CI failure handling and reporting.

Use the `regression` suite for regular execution.

## API Documentation

[Swagger UI](https://shawarma.threadqa.ru/swagger-ui/index.html)