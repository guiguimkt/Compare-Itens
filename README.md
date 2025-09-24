# Getting Started

### Reference Documentation

## Frameworks and Libraries

- **Java**: Main language of the project, compatible with JDK 21.

- **Spring Boot**: Framework for rapid development of Java applications, facilitating configuration and component integration.

- **Version**: 3.5.6 (as referenced in the Maven plugin).

- **Spring Web**: Spring Boot module for building web applications and REST APIs.

- **Maven**: Build automation and dependency management tool.

- **JUnit 5**: Unit testing framework.

- **Mockito**: Library for creating mocks in tests.

- **Spring Boot Maven Plugin**: Plugin for packaging, running, and creating Docker images of the application.

- **GitHub Copilot**: AI-powered code completion tool to assist in writing code.

*Other dependencies may be present in the `pom.xml`, but these are the main ones for the project's operation and testing.

---

## API Design and Architectural Structure

### API Design

The API follows RESTful principles, providing clear and predictable endpoints for product management. Each endpoint uses standard HTTP methods and status codes, ensuring easy integration and consistent behavior for clients. The main endpoints include:

- **GET /products**: Retrieves all products.
- **GET /products/search?name={name}**: Searches for products by name.
- **GET /products/top-rated?limit={n}**: Returns the top-rated products, limited by the specified number.

Responses are standardized, with successful requests returning data in JSON format and errors following a consistent structure with an `errors` field containing descriptive messages.

### Architectural Structure

The project is structured using the layered architecture pattern, which separates concerns and improves maintainability:

- **Controller Layer**: Handles HTTP requests and responses. Controllers are annotated with `@RestController` and delegate business logic to the service layer.
- **Service Layer**: Contains business logic and orchestrates operations between controllers and repositories. Services are annotated with `@Service`.
- **Model/Domain Layer**: Defines the core entities (e.g., `Product`) used throughout the application.

This separation allows for easier testing, scalability, and future enhancements, following best practices for Spring Boot applications.

---

## REST Endpoints Structure

The project exposes RESTful endpoints, usually implemented in Spring controllers (`@RestController`).

A typical endpoint example:

- **GET /products**  
Returns a list of products.
- **GET /products/search?name={nome}**  
Returns a list of products with the text provided
- **GET /products/top-rated?limit={n}**  
Returns a list of the top rated products

## Response Structure

### Success (HTTP 200):

```json
[
  {
    "productName": "Notebook Dell Inspiron 15",
    "imgUrl": "https://...",
    "description": "Product description",
    "price": 3500.0,
    "rating": 4.5,
    "specifications": "Technical specifications"
  }
  // ... other products
]

Validation error (HTTP 400 ou 422):


{
    "errors": [
        "field1: must not be null",
        "field2: must be positive"
    ]
}

Internal error (HTTP 500):


{
    "errors": [
        "Erro ao buscar produtos"
    ]
}

Error responses follow a pattern with the errors field, which is a list of descriptive messages about the problem.

This pattern makes error handling easier on the frontend and keeps the API consistent.