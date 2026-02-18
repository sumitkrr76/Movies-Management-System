# Spring Boot MongoDB Application

This is a Spring Boot application configured to work with MongoDB. It provides a basic structure for building a RESTful API with MongoDB as the database.

## Project Structure

The project follows a standard Maven structure with the following key components:

- **src/main/java/com/example/springbootmongodbapp**: Contains the main application code.
  - **SpringbootMongodbAppApplication.java**: The entry point of the Spring Boot application.
  - **config/MongoConfig.java**: Configuration for MongoDB.
  - **controller/SampleController.java**: REST controller for handling HTTP requests.
  - **model/SampleModel.java**: Data model representing the structure of the data.
  - **repository/SampleRepository.java**: Interface for CRUD operations on the data model.

- **src/main/resources**: Contains application resources.
  - **application.properties**: Configuration properties for the application.
  - **README.md**: Documentation specific to the application.

- **src/test/java/com/example/springbootmongodbapp**: Contains test cases for the application.

- **pom.xml**: Maven configuration file for managing dependencies and build settings.

## Getting Started

1. **Clone the repository**:
   ```
   git clone <repository-url>
   ```

2. **Navigate to the project directory**:
   ```
   cd springboot-mongodb-app
   ```

3. **Build the project**:
   ```
   mvn clean install
   ```

4. **Run the application**:
   ```
   mvn spring-boot:run
   ```

5. **Access the API**: The application will be running on `http://localhost:8080`.

## Dependencies

This project uses the following dependencies:
- Spring Boot Starter Web
- Spring Boot Starter Data MongoDB

## License

This project is licensed under the MIT License. See the LICENSE file for more details.