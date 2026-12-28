
# ShopSphere API

A Spring Boot REST API for managing products, inventory stock, and customer orders.

## Features

- Create and manage products
- Retrieve all products
- Search products by ID
- Check product stock
- Place customer orders
- Retrieve order details
- Automatic stock reduction after successful orders
- Request validation
- Global exception handling
- Swagger API documentation
- JUnit and Mockito automated tests

## Technologies Used

- Java 17
- Spring Boot 3.4.13
- Spring Data JPA
- Maven
- H2 Database
- JUnit 5
- Mockito
- Swagger / OpenAPI

## Project Requirements

- Java JDK 17 or later
- Maven
- Visual Studio Code or any Java IDE

## How to Run the Project

### 1. Clone the repository

git clone https://github.com/sasikumar-tech26/shopsphere-api.git

### 2. Navigate to the project folder

cd shopsphere-api

### 3. Build the project

mvn clean install

### 4. Run the application

mvn spring-boot:run

The application starts at:

http://localhost:8080

To use another port:

mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8082"

## Swagger API Documentation

Open Swagger UI in your browser:

http://localhost:8080/swagger-ui.html

Swagger allows you to view and test all available API endpoints.

## API Endpoints

### Product APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /products | Create a product |
| GET | /products | Get all products |
| GET | /products/{id} | Get product by ID |
| GET | /products/{id}/stock | Get product stock |

### Order APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /orders | Place a new order |
| GET | /orders | Get all orders |
| GET | /orders/{id} | Get order by ID |

## Example Requests

### Create Product

POST /products

Request Body:

{
  "name": "Laptop",
  "price": 45000.00,
  "stockQuantity": 10
}

### Get All Products

GET /products

### Get Product by ID

GET /products/1

### Get Product Stock

GET /products/1/stock

### Place an Order

POST /orders

Request Body:

{
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}

### Get All Orders

GET /orders

### Get Order by ID

GET /orders/1

## Error Handling

The application provides structured JSON error responses.

### 400 Bad Request

Returned when request validation fails or an order is rejected.

### 404 Not Found

Returned when a requested product or order does not exist.

Example:

{
  "status": 404,
  "error": "Not Found",
  "message": "Product 999 not found."
}

## Running Automated Tests

Execute:

mvn test

JUnit 5 and Mockito are used to test the OrderService.

Test cases include:

- Successful order creation
- Insufficient stock rejection
- Missing product handling
- Stock reduction after a successful order

## Database

The project uses an H2 in-memory database with Spring Data JPA.

Database URL:

jdbc:h2:mem:shopsphere

## Author

Sasikumar S

## GitHub Repository

https://github.com/sasikumar-tech26/shopsphere-api
