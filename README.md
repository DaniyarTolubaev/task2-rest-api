Task 2 – REST API (Spring Boot)
This project is a simple REST API built with Spring Boot.
It demonstrates CRUD operations, layered architecture, DTO usage and API documentation with Swagger.

Technologies
Java 17
Spring Boot
Spring Web
Spring Data JPA
H2 Database
Swagger / OpenAPI (springdoc)

product
├── api
│   ├── ProductController
│   ├── request (DTO)
│   └── response (DTO)
├── domain
│   └── Product
├── repository
│   └── ProductRepository
├── service
│   └── ProductService
└── support
└── ProductMapper

Available endpoints
Create product
POST /api/products

{
"name": "laptop",
"price": 4500
}

Get all products
GET /api/products

Get product by id
GET /api/products/{id}

Get product by id
GET /api/products/{id}

{
"name": "Updated product",
"price": 10000
}

Delete product
DELETE /api/products/{id}

Swagger UI
Swagger UI is available at:

http://localhost:8080/swagger-ui/index.html

It allows testing all endpoints directly in the browser.

Screenshots
Swagger – all endpoints
![Swagger overview](screenshots/img1.png)
Create product (POST)
![Create product](screenshots/img2.png)
Get product  (GET)
![Get product](screenshots/img3.png)
Get product by id  (GET)
![Update product](screenshots/img4.png)
Update product (PUT)
![Update product](screenshots/img5.png)
Delete product (DELETE)
![Delete product](screenshots/img6.png)

How to run
Run the application from IntelliJ IDEA
Open browser and go to:

http://localhost:8080/swagger-ui/index.html

Status
Task 2 completed ✅

