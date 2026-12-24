# ShopSphere API (Week 3)

A Spring Boot REST API for products and orders, backed by an in-memory H2 database
(Spring Data JPA). Stock rules from Weeks 1-2 are reused in the service layer.

## Requirements

- JDK 17+
- Maven 3.9+ (`mvn -version`), or the Maven wrapper (`mvnw`) if you generated the project at start.spring.io

## Run

```
mvn spring-boot:run
```

The API starts on http://localhost:8080. Data lives in memory, so it is lost when the app stops.

## Endpoints

| Method | URL | Success | Errors |
|---|---|---|---|
| POST | /products | 201 | 400 invalid body |
| GET | /products | 200 | |
| GET | /products/{id} | 200 | 404 unknown id |
| POST | /orders | 201 | 400 not enough stock / invalid body, 404 unknown product |
| GET | /orders | 200 | |
| GET | /orders/{id} | 200 | 404 unknown id |

Request bodies:

```json
POST /products
{ "name": "Laptop", "price": 999.50, "stockQuantity": 10 }

POST /orders
{ "items": [ { "productId": 1, "quantity": 2 } ] }
```

## H2 console

Open http://localhost:8080/h2-console and use:

- JDBC URL: `jdbc:h2:mem:shopsphere`
- User: `sa`
- Password: (empty)

Tables: `PRODUCT`, `ORDERS`, `ORDER_ITEMS`.

## Test with curl (Windows Command Prompt)

`-i` shows the HTTP status line.

```
curl -i -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Laptop\",\"price\":999.50,\"stockQuantity\":10}"
curl -i -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Mouse\",\"price\":19.99,\"stockQuantity\":5}"
curl -i http://localhost:8080/products
curl -i http://localhost:8080/products/1
curl -i http://localhost:8080/products/99

curl -i -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"items\":[{\"productId\":1,\"quantity\":2},{\"productId\":2,\"quantity\":3}]}"
curl -i http://localhost:8080/products
curl -i http://localhost:8080/orders/1
curl -i http://localhost:8080/orders/99

curl -i -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"items\":[{\"productId\":1,\"quantity\":1},{\"productId\":2,\"quantity\":99}]}"
curl -i http://localhost:8080/products
```
