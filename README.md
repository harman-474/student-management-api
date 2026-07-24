# Student Management REST API

A RESTful Student Management API built with **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **MySQL**. This project demonstrates backend development best practices including layered architecture, CRUD operations, validation, exception handling, pagination, and sorting.

---

## Features

* CRUD Operations (Create, Read, Update, Delete)
* RESTful API Design
* Spring Data JPA & Hibernate
* MySQL Database Integration
* Bean Validation
* Global Exception Handling
* Custom Exceptions
* Pagination
* Sorting
* CORS Support
* Maven Build System

---

## Tech Stack

* Java 25
* Spring Boot 4.1.0
* Spring Data JPA
* Hibernate ORM
* MySQL
* Maven
* Jakarta Validation
* Git & GitHub

---

## Project Structure

```text
src
└── main
    ├── java
    │   └── com.harman.studentmanagementapi
    │       ├── controller
    │       ├── entity
    │       ├── exception
    │       ├── repository
    │       └── service
    └── resources
        └── application.properties
```

---

## API Endpoints

| Method | Endpoint         | Description                                      |
| ------ | ---------------- | ------------------------------------------------ |
| GET    | `/students`      | Get all students (supports pagination & sorting) |
| GET    | `/students/{id}` | Get student by ID                                |
| POST   | `/students`      | Create a new student                             |
| PUT    | `/students/{id}` | Update an existing student                       |
| DELETE | `/students/{id}` | Delete a student                                 |

---

## Pagination & Sorting Examples

Retrieve the first page:

```http
GET /students?page=0&size=5
```

Sort by name:

```http
GET /students?sortBy=name
```

Sort by age in descending order:

```http
GET /students?sortBy=age&direction=desc
```

Combine pagination and sorting:

```http
GET /students?page=0&size=5&sortBy=name&direction=asc
```

---

## Validation

The API validates incoming requests using Jakarta Bean Validation.

Examples include:

* Name cannot be blank
* Email must be valid
* Age must be within the allowed range

Invalid requests return structured JSON error responses.

---

## Exception Handling

The project includes:

* Custom `StudentNotFoundException`
* Global exception handling using `@ControllerAdvice`
* Validation exception handling
* Consistent JSON error responses

---

## Running the Project

### Clone the repository

```bash
git clone https://github.com/harman-474/student-management-api.git
```

### Navigate to the project

```bash
cd student-management-api
```

### Configure MySQL

Create a database:

```sql
CREATE DATABASE student_management;
```

Update `application.properties` with your MySQL username and password.

### Run the project

```bash
mvn spring-boot:run
```

---

## Future Improvements

* Spring Security
* JWT Authentication
* Role-Based Authorization
* DTO Layer
* Unit & Integration Testing
* Docker Support
* OpenAPI / Swagger Documentation (when fully compatible with Spring Boot 4)

---

## Author

**Harman Sodhi**

GitHub: https://github.com/harman-474
