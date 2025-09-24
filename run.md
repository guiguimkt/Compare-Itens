
# How to Run the Project

## Prerequisites

- **Java 21** installed and configured in your PATH.
- **Maven** installed (version 3.8 or higher).
- (Optional) **Docker** installed if you want to run the project in a container.

---

## Running Locally

1. Clone the repository:

git clone <repository-url>
cd <project-name>
   

2. Build the project and download dependencies:
   
mvn clean install
   

3. Start the application:
   
mvn spring-boot:run
   
   The application will be available at `http://localhost:8080`.

---

## Running Tests

To run all automated tests:

mvn test

---

## Running with Docker (Optional)

1. Build the Docker image:
   
mvn spring-boot:build-image

2. Run the container:
   
docker run -p 8080:8080 <image-name>

---

## Available Endpoints

- `GET /products`
- `GET /products/search?name={name}`
- `GET /products/top-rated?limit={n}`

See `README.md` for more details about the endpoints and response examples.