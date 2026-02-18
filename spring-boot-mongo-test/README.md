# Spring Boot Mongo Test

This project is a Spring Boot application configured to disable MongoDB autoconfiguration for testing purposes. It provides a basic setup for testing without requiring a MongoDB instance.

## Project Structure

```
spring-boot-mongo-test
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── Application.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       ├── java
│       │   └── com
│       │       └── example
│       │           └── ApplicationTests.java
│       └── resources
│           └── application.properties
├── pom.xml
└── README.md
```

## Setup Instructions

1. **Clone the repository:**
   ```
   git clone <repository-url>
   cd spring-boot-mongo-test
   ```

2. **Build the project:**
   Ensure you have Maven installed, then run:
   ```
   mvn clean install
   ```

3. **Run the application:**
   You can run the application using:
   ```
   mvn spring-boot:run
   ```

## Testing

The project includes test cases that can be run using:
```
mvn test
```

## Configuration

The application is configured to exclude MongoDB autoconfiguration in the `src/main/resources/application.properties` file:

```properties
spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration,org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration
spring.main.allow-bean-definition-overriding=true
```

## Additional Information

For more details on Spring Boot, refer to the [official documentation](https://spring.io/projects/spring-boot).