# Spring Boot MongoDB Application

This is a Spring Boot application that demonstrates how to integrate MongoDB with a simple RESTful API.

## Project Structure

```
springboot-mongodb-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── springbootmongodbapp
│   │   │               ├── SpringbootMongodbAppApplication.java
│   │   │               ├── config
│   │   │               │   └── MongoConfig.java
│   │   │               ├── controller
│   │   │               │   └── SampleController.java
│   │   │               ├── model
│   │   │               │   └── SampleModel.java
│   │   │               └── repository
│   │   │                   └── SampleRepository.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── README.md
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── springbootmongodbapp
│                       └── SpringbootMongodbAppApplicationTests.java
├── pom.xml
└── README.md
```

## Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd springboot-mongodb-app
   ```

2. **Configure MongoDB**:
   Ensure that you have MongoDB installed and running. Update the `application.properties` file with your MongoDB connection settings.

3. **Build the project**:
   Use Maven to build the project:
   ```bash
   mvn clean install
   ```

4. **Run the application**:
   You can run the application using the following command:
   ```bash
   mvn spring-boot:run
   ```

## Usage

Once the application is running, you can access the REST API endpoints defined in `SampleController`. Use tools like Postman or curl to interact with the API.

## Testing

Unit tests are provided in the `src/test/java/com/example/springbootmongodbapp/SpringbootMongodbAppApplicationTests.java` file. You can run the tests using:
```bash
mvn test
```

## License

This project is licensed under the MIT License. See the LICENSE file for more details.