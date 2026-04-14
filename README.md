# Pet Management REST API

A Spring Boot REST API application for managing pets.

## Overview

This application provides a complete CRUD (Create, Read, Update, Delete) REST API for managing pet information. It follows best practices for Spring Boot development with a clean, layered architecture.

## Features

- **Create** new pets
- **Retrieve** pet information (by ID or all pets)
- **Update** existing pets
- **Delete** pets
- Input validation
- Global exception handling
- Database abstraction layer (prepared for future migration to NoSQL)

## Technology Stack

- **Java 17**
- **Spring Boot 4.0.5**
- **Spring Web** - REST API endpoints
- **Spring Validation** - Request validation
- **Gradle** - Build tool
- **JUnit 5** - Testing framework

## Architecture

The application follows a layered architecture pattern:

```
Controller Layer (REST endpoints)
    ↓
Service Layer (Business logic)
    ↓
Repository Layer (Data access)
    ↓
In-Memory Storage (Mock database)
```

### Key Components

- **Entity**: `Pet` - Domain model
- **DTOs**: `PetRequest`, `PetResponse` - Data transfer objects for API communication
- **Repository**: `PetRepository` interface with `InMemoryPetRepository` implementation
- **Service**: `PetService` - Business logic layer
- **Controller**: `PetController` - REST API endpoints
- **Exception Handling**: Global exception handler for consistent error responses

## Pet Entity

A pet has the following properties:

- `id` (Long, auto-generated)
- `name` (String, required)
- `species` (String, required - e.g., "Dog", "Cat", "Rabbit")
- `age` (Integer, optional, must be ≥ 0)
- `ownerName` (String, optional)

## API Endpoints

### Base URL
```
http://localhost:8080/api/pets
```

### Endpoints

#### 1. Create a Pet
```http
POST /api/pets
Content-Type: application/json

{
  "name": "Buddy",
  "species": "Dog",
  "age": 3,
  "ownerName": "John Doe"
}
```

**Response**: `201 Created`
```json
{
  "id": 1,
  "name": "Buddy",
  "species": "Dog",
  "age": 3,
  "ownerName": "John Doe"
}
```

#### 2. Get All Pets
```http
GET /api/pets
```

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "name": "Buddy",
    "species": "Dog",
    "age": 3,
    "ownerName": "John Doe"
  },
  ...
]
```

#### 3. Get Pet by ID
```http
GET /api/pets/{id}
```

**Response**: `200 OK`
```json
{
  "id": 1,
  "name": "Buddy",
  "species": "Dog",
  "age": 3,
  "ownerName": "John Doe"
}
```

#### 4. Update a Pet
```http
PUT /api/pets/{id}
Content-Type: application/json

{
  "name": "Buddy Updated",
  "species": "Dog",
  "age": 4,
  "ownerName": "John Smith"
}
```

**Response**: `200 OK`
```json
{
  "id": 1,
  "name": "Buddy Updated",
  "species": "Dog",
  "age": 4,
  "ownerName": "John Smith"
}
```

#### 5. Delete a Pet
```http
DELETE /api/pets/{id}
```

**Response**: `204 No Content`

### Error Responses

#### Resource Not Found (404)
```json
{
  "status": 404,
  "message": "Pet with id 99 not found",
  "timestamp": "2026-04-14T10:30:00"
}
```

#### Validation Error (400)
```json
{
  "status": 400,
  "message": "Validation failed",
  "timestamp": "2026-04-14T10:30:00",
  "errors": {
    "name": "Name is required",
    "species": "Species is required",
    "age": "Age must be greater than or equal to 0"
  }
}
```

## Running the Application

### Prerequisites
- Java 17 or higher
- Gradle (included via wrapper)

### Build the Project
```bash
./gradlew clean build
```

### Run the Application
```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

### Run Tests
```bash
./gradlew test
```

## Database Migration Readiness

The application is designed to facilitate future migration from a relational database to a non-relational database:

1. **Repository Abstraction**: The `PetRepository` interface abstracts the data access layer
2. **Loose Coupling**: Services depend on the interface, not the implementation
3. **DTO Pattern**: Separation between API models and domain entities

To migrate to a different database:
1. Create a new implementation of `PetRepository` (e.g., `MongoDbPetRepository`)
2. Update the Spring configuration to use the new implementation
3. The rest of the application remains unchanged

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/demo_pets/
│   │       ├── controller/
│   │       │   └── PetController.java
│   │       ├── dto/
│   │       │   ├── PetRequest.java
│   │       │   └── PetResponse.java
│   │       ├── entity/
│   │       │   └── Pet.java
│   │       ├── exception/
│   │       │   ├── GlobalExceptionHandler.java
│   │       │   └── ResourceNotFoundException.java
│   │       ├── repository/
│   │       │   ├── PetRepository.java
│   │       │   └── InMemoryPetRepository.java
│   │       ├── service/
│   │       │   └── PetService.java
│   │       └── DemoPetsApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── com/example/demo_pets/
            └── controller/
                └── PetControllerTest.java
```

## Testing

The application includes comprehensive integration tests covering:
- Creating pets
- Retrieving pets (by ID and all)
- Updating pets
- Deleting pets
- Validation scenarios
- Error handling

## Best Practices Implemented

1. **Layered Architecture**: Clear separation of concerns
2. **DTO Pattern**: Separation between API models and domain entities
3. **Input Validation**: Using Jakarta Bean Validation
4. **Exception Handling**: Global exception handler for consistent error responses
5. **RESTful Design**: Proper HTTP methods and status codes
6. **Dependency Injection**: Constructor-based injection
7. **Interface Abstraction**: Repository pattern for data access
8. **Comprehensive Testing**: Integration tests for all endpoints
9. **Thread Safety**: Concurrent collections in the in-memory repository
10. **Documentation**: Clear code comments and README



