# Book Management System Demo

A production-ready demo project showcasing Spring Boot 3, Java 21, REST, and GraphQL.

## Tech Stack
- **Java 21**
- **Spring Boot 3.4.2**
- **Spring Data JPA** (PostgreSQL)
- **Spring for GraphQL**
- **Lombok** & **MapStruct**
- **Testcontainers** (PostgreSQL)
- **Docker** & **Docker Compose**

## Getting Started

### Prerequisites
- Docker and Docker Compose
- Java 21 (optional if using Docker)
- Maven (optional if using Docker)

### Run with Docker Compose
```bash
docker compose up --build
```
The application will be available at `http://localhost:8080`.

### Run Locally
1. Start PostgreSQL (e.g., via Docker):
   ```bash
   docker run --name book-postgres -e POSTGRES_DB=bookdb -e POSTGRES_USER=bookuser -e POSTGRES_PASSWORD=bookpass -p 5432:5432 -d postgres:16-alpine
   ```
2. Build and run the app:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

## API Documentation

### REST API (Base: `/api/books`)

#### 1. Create a Book
```bash
curl -X POST http://localhost:8080/api/books \
-H "Content-Type: application/json" \
-d '{
  "title": "Clean Code",
  "isbn": "978-0132350884",
  "price": 44.99,
  "authorId": 1
}'
```

#### 2. Get All Books
```bash
curl http://localhost:8080/api/books
```

#### 3. Get Book by ID
```bash
curl http://localhost:8080/api/books/1
```

### GraphQL API (Endpoint: `/graphql`)

#### 1. Fetch only title and price
```graphql
query {
  books {
    title
    price
  }
}
```
**Why GraphQL?** In REST, `GET /api/books` returns the full object (including author details). Here, we only fetch the fields we need, reducing payload size.

#### 2. Nested Fetching
```graphql
query {
  books {
    title
    author {
      name
    }
  }
}
```
**Why GraphQL?** This avoids "N+1" problems or multiple REST calls (one for books, then one per author) by fetching related data in a single request.

#### 3. Create Book Mutation
```bash
curl -X POST http://localhost:8080/graphql \
-H "Content-Type: application/json" \
-d '{"query": "mutation { createBook(title: \"Refactoring\", isbn: \"978-0134757599\", price: 50.0, authorId: 1) { id title author { name } } }"}'
```

## Testing
Run all tests including integration tests (requires Docker for Testcontainers):
```bash
mvn clean verify
```
