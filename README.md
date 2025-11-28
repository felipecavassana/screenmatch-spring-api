# ScreenMatch Spring API

[![Java](https://img.shields.io/badge/language-Java-blue.svg)](#)
[![Maven Wrapper](https://img.shields.io/badge/build-maven%20wrapper-brightgreen.svg)](#)

Small Spring Framework-based API for experimenting and testing Spring configurations.

## Table of Contents

- [About](#about)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Quickstart](#quickstart)
    - [Run with Maven Wrapper](#run-with-maven-wrapper)
    - [Build a JAR](#build-a-jar)
- [Configuration](#configuration)
- [API Exploration](#api-exploration)
- [Tests](#tests)
- [Development & Contribution](#development--contribution)
- [Recommended CI (example)](#recommended-ci-example)
- [License](#license)
- [Contact](#contact)

## About

ScreenMatch Spring API is a small Java application using the Spring Framework intended to experiment with and demonstrate Spring configurations and API behavior. It is organized to be easy to build, run, and extend.

## Features

- Spring-based REST API (controllers under `src/main/java`)
- Maven Wrapper included for reproducible builds
- Standard Maven project layout suitable for examples and small services

## Tech Stack

- Java (100% of repository code)
- Spring Framework / Spring Boot (project structure)
- Maven (build tool; Maven Wrapper included)

## Prerequisites

- JDK 11+ (or the Java version your project targets; Java 17 recommended for modern Spring Boot)
- Git (to clone the repo)
- No global Maven installation required thanks to the included Maven Wrapper (`mvnw` / `mvnw.cmd`)

## Quickstart

Clone the repository:

```bash
git clone https://github.com/felipecavassana/screenmatch-spring-api.git
cd screenmatch-spring-api
```

### Run with Maven Wrapper

Run the application directly (uses project's Maven Wrapper):

Unix / macOS:
```bash
./mvnw spring-boot:run
```

Windows (Powershell / CMD):
```powershell
mvnw.cmd spring-boot:run
```

The application will start on the configured port (default Spring Boot port 8080 unless overridden).

### Build a JAR

To build an executable JAR:

```bash
./mvnw clean package
```

Then run:

```bash
java -jar target/*.jar
```

## Configuration

Application configuration is typically in `src/main/resources/application.properties` or `application.yml`. Common configuration items:

- Server port: `server.port`
- Datasource settings (if applicable)
- Logging levels: `logging.level.<package>=DEBUG|INFO|WARN`

Check the `src/main/resources` directory for any existing configuration files and environment-specific overrides.

## API Exploration

If the project includes controller classes, you can discover endpoints by:

- Reading controller source files under `src/main/java` (look for `@RestController`, `@Controller`, `@RequestMapping`, etc.).
- Running the application and visiting the endpoints (default `http://localhost:8080`).
- If OpenAPI/Swagger is added (recommended), visit the Swagger UI endpoint (commonly `/swagger-ui.html` or `/swagger-ui/index.html`) to view docs and try endpoints.

Suggested improvement: add Springdoc OpenAPI to auto-generate API docs:
```xml
<!-- Example dependency to add in pom.xml -->
<dependency>
  <groupId>org.springdoc</groupId>
  <artifactId>springdoc-openapi-ui</artifactId>
  <version>1.7.0</version>
</dependency>
```

## Tests

Run the test suite with:

```bash
./mvnw test
```

Add unit and integration tests under:
- `src/test/java` (unit tests)
- `src/test/resources` (test resources)

Use profiles to separate integration tests (e.g., `-Dspring.profiles.active=test`).

## Development & Contribution

- Follow standard GitHub flow: feature branches -> PRs -> reviews -> merge.
- Keep commits small and focused; write descriptive commit messages.
- Use consistent code style and format (consider adding a Checkstyle or Spotless configuration).
- Write unit tests for new features and bug fixes.

Suggested branch naming:
- feature/<short-description>
- fix/<short-description>
- chore/<short-description>

Pull request template and contributing guide are recommended to streamline collaboration.

## Recommended CI (example)

A basic GitHub Actions workflow to build and test on push can be used (file: `.github/workflows/ci.yml`):

```yaml
name: CI
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          distribution: 'temurin'
          java-version: '17'
      - name: Build and test
        run: ./mvnw -B clean verify
```

Adjust the Java version to match your project target.

## License

No LICENSE file was detected in the repository. If you intend to make the project open source, add a license (for example MIT, Apache-2.0). For example, to add the MIT license create a `LICENSE` file with the MIT text and reference it in the README.

## Contact

Maintainer: felipecavassana

For questions or contributions, open issues or pull requests in this repository.

---
