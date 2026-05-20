# First REST API Project

## Project Description

This project is a Spring Boot REST API application developed as part of a Java backend assignment.

The application provides full CRUD functionality for managing products using:

* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Swagger/OpenAPI
* Maven

The API allows users to:

* Create products
* Retrieve products
* Update products
* Delete products
* View API documentation using Swagger UI

---

# Technologies Used

| Technology      | Purpose               |
| --------------- | --------------------- |
| Java            | Programming language  |
| Spring Boot     | Backend framework     |
| Spring Web      | REST API development  |
| Spring Data JPA | Database operations   |
| H2 Database     | In-memory database    |
| Swagger/OpenAPI | API documentation     |
| Maven           | Dependency management |
| IntelliJ IDEA   | IDE                   |

---

# Project Structure

```text
com.example.firstrestapi
│
├── api
│   ├── ProductController
│   ├── request
│   └── response
│
├── domain
│   └── Product
│
├── repository
│   └── ProductRepository
│
├── service
│   └── ProductService
│
├── support
│   ├── ProductMapper
│   ├── ProductExceptionHandler
│   └── exception
│       └── ProductNotFoundException
│
├── shared
│   └── api
│       └── response
│           └── ErrorMessageResponse
│
└── FirstRestApiApplication
```

---

# Features

## CRUD Operations

The application supports all CRUD operations:

| Operation         | HTTP Method | Endpoint              |
| ----------------- | ----------- | --------------------- |
| Create Product    | POST        | /api/v1/products      |
| Get Product By ID | GET         | /api/v1/products/{id} |
| Get All Products  | GET         | /api/v1/products      |
| Update Product    | PUT         | /api/v1/products/{id} |
| Delete Product    | DELETE      | /api/v1/products/{id} |

---

# Swagger/OpenAPI

Swagger UI is integrated into the project for API documentation and testing.

## Swagger URL

```text
http://localhost:8080/swagger-ui/index.html
```

## OpenAPI JSON Documentation

```text
http://localhost:8080/v3/api-docs
```

---

# H2 Database

The application uses an in-memory H2 database.

## H2 Console URL

```text
http://localhost:8080/console
```

## JDBC URL

```text
jdbc:h2:mem:testdb
```

---

# Example Requests

## Create Product

### Request

```http
POST /api/v1/products
```

### Request Body

```json
{
  "name": "Laptop"
}
```

### Response

```json
{
  "id": 1,
  "name": "Laptop"
}
```

---

# Get Product By ID

### Request

```http
GET /api/v1/products/1
```

### Response

```json
{
  "id": 1,
  "name": "Laptop"
}
```


# Get All Products

### Request

```http
GET /api/v1/products
```

### Response

```json
[
  {
    "id": 1,
    "name": "Laptop"
  },
  {
    "id": 2,
    "name": "Phone"
  }
]
```


# Update Product

### Request

```http
PUT /api/v1/products/1
```

### Request Body

```json
{
  "name": "Gaming Laptop"
}
```

### Response

```json
{
  "id": 1,
  "name": "Gaming Laptop"
}
```


# Delete Product

### Request

```http
DELETE /api/v1/products/1
```

### Response

```text
204 No Content
```

---

# Exception Handling

The project includes global exception handling using:

* @ControllerAdvice
* @ExceptionHandler

If a product does not exist, the API returns:

```json
{
  "message": "Product not found"
}
```

with HTTP status:

```text
404 NOT FOUND
```

---

# How to Run the Project

## 1. Clone Repository

```bash
git clone <repository-url>
```

---

## 2. Open Project

Open the project using IntelliJ IDEA.

---

## 3. Install Dependencies

Maven automatically downloads dependencies.

If needed:

```text
Right Click Project → Maven → Reload Project
```

---

## 4. Run Application

Run:

```text
FirstRestApiApplication
```

---

## 5. Verify Startup

Console should display:

```text
Started FirstRestApiApplication
```

---

# Testing the API

The API can be tested using:

* Swagger UI
* Postman
* Browser (GET endpoints)

---

# Author

Student Name: Anesu Chinyama

Student ID: 74851
---

# Conclusion

This project demonstrates the development of a professional REST API using Spring Boot.

The application follows layered architecture principles and implements:

* RESTful endpoints
* CRUD functionality
* Exception handling
* Swagger documentation
* H2 database integration
* Spring Data JPA

The project provides a strong foundation for developing scalable backend applications using Java and Spring Boot.
