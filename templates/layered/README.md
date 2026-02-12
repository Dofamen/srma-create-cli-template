# __PROJECT_NAME_PASCAL__

Spring Boot application generated with srma-create.

## Getting Started

### Prerequisites
- Java __JAVA_VERSION__
- Maven or Gradle

### Running the Application

#### Using Maven:
```bash
mvn spring-boot:run
```

#### Using Gradle:
```bash
./gradlew bootRun
```

### Building the Application

#### Using Maven:
```bash
mvn clean package
```

#### Using Gradle:
```bash
./gradlew build
```

## Project Structure

This project follows a layered architecture:

- **Controller Layer**: REST API endpoints (`controller` package)
- **Service Layer**: Business logic (`service` package)
- **Repository Layer**: Data access (`repository` package)

## API Endpoints

- `GET /api/hello` - Hello endpoint

## Configuration

Application configuration can be found in:
- `src/main/resources/application.properties`
- `src/main/resources/application.yaml`
