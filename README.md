# Library Management API

Spring Boot REST API for managing Authors, Books, Members and Borrow Records.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA / Hibernate
- H2 In-Memory Database
- Maven
- JUnit5 + Mockito
- OpenAPI YAML

---

## Features

- Create / Read / Update Authors
- Create / Read / Update / Delete Books
- Register / Read / Update Members
- Borrow Books
- Return Books
- Borrow History Tracking
- Validation using DTOs
- Global Exception Handling
- Configurable loan duration and borrow limit

---

## Project Structure

```text
controller
service
repository
entity
dto
exception
config
```

---

## Configuration

Values configured in:

```text
src/main/resources/application.properties
```

Example:

```properties
app.name=Library Management API
app.version=1.0

library.loan-period-days=14
library.max-active-borrows-per-member=3
```

---

## Running the Application

### Clone Project

```bash
git clone <your-repository-url>
cd library-management
```

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## H2 Database Console

Open:

```text
http://localhost:8080/h2-console
```

Use:

```text
JDBC URL:
jdbc:h2:mem:librarydb

Username:
sa

Password:
(blank)
```

---

## Sample API Requests

### Create Author

```bash
curl -X POST http://localhost:8080/api/authors \
-H "Content-Type: application/json" \
-d '{
  "name":"JK Rowling",
  "email":"jk@test.com"
}'
```

### Get All Authors

```bash
curl http://localhost:8080/api/authors
```

### Create Book

```bash
curl -X POST http://localhost:8080/api/books \
-H "Content-Type: application/json" \
-d '{
  "title":"Java Basics",
  "isbn":"ISBN001",
  "authorId":1
}'
```

### Create Member

```bash
curl -X POST http://localhost:8080/api/members \
-H "Content-Type: application/json" \
-d '{
  "name":"Ash",
  "email":"ash@test.com",
  "phone":"9999999999"
}'
```

### Borrow Book

```bash
curl -X POST http://localhost:8080/api/borrows \
-H "Content-Type: application/json" \
-d '{
  "bookId":1,
  "memberId":1
}'
```

### Return Book

```bash
curl -X PUT \
http://localhost:8080/api/borrows/1/return
```

---

## API Documentation

OpenAPI specification file:

```text
openapi.yaml
```

---

## Testing

Run tests:

```bash
mvn test
```

Unit tests implemented using:

- JUnit5
- Mockito

---

## Author

Ashirbad Rout