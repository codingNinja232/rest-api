# Hello World REST API

A simple Spring Boot REST API that returns "Hello World" as response.

mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=10001"

## Project Structure

```
rest-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── HelloWorldApiApplication.java
│   │   │   └── controller/
│   │   │       └── HelloController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Technologies

- Java 17
- Spring Boot 3.2.0
- Maven

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Get Hello World

- **URL:** `/api/hello`
- **Method:** `GET`
- **Response:** `Hello World`

Example:
```bash
curl http://localhost:8080/api/hello
```

Response:
```
Hello World
```

## Configuration

The application is configured via `src/main/resources/application.properties`:

- `server.port=8080` - Server port
- `server.servlet.context-path=/api` - Base path for all API endpoints

## Testing

Run tests with:
```bash
mvn test
```

## License

This project is licensed under the MIT License.
