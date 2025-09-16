# MongoDB CRUD with Spring Boot

A simple CRUD project developed with **Spring Boot** and **MongoDB** for learning and experimentation purposes.

## Objective

This project was created with the main focus of **learning and experimenting** with MongoDB in a Spring Boot environment. The objective was not to implement development best practices, but rather to create a functional basic CRUD to:

- Understand the integration between Spring Boot and MongoDB
- Experiment with basic NoSQL database operations
- Gain practical experience before applying concepts in more robust projects

## Stack

- **Java** - Programming language
- **Spring Boot** - Main framework
- **Spring Data MongoDB** - For MongoDB integration
- **MongoDB** - NoSQL database
- **Docker** - For MongoDB containerization
- **Lombok** - For boilerplate reduction
- **Maven** - Dependency manager

## Project Structure

```
src/main/java/dev/tonslima/mongodb/
├── controller/
│   └── UserController.java    # REST Endpoints
├── domain/
│   └── User.java             # Entity/Model
├── repository/
│   └── UserRepository.java   # Data access interface
├── service/
│   └── UserService.java      # Business logic
└── MongodbApplication.java   # Main class
```

## How to Run

### Prerequisites
- Java 21+
- Docker and Docker Compose
- Maven

### Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Mongodb
   ```

2. **Start MongoDB with Docker**
   ```bash
   docker-compose up -d
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **The application will be available at**: `http://localhost:8080`
5. **MongoDB's web interface will be at**: `http://localhost:8081`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/users` | Create a new user |
| `GET` | `/users` | List all users |
| `GET` | `/users/{id}` | Get user by ID |
| `PATCH` | `/users/{id}` | Update user |
| `DELETE` | `/users/{id}` | Delete user |

### Example Payload (User)
```json
{
  "name": "John Silva",
  "email": "john@email.com"
}
```

## Testing the API

You can test the endpoints using curl, Postman, Insomnia, or any HTTP client:

```bash
# Create user
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@email.com"}'

# List all
curl http://localhost:8080/users

# Get by ID
curl http://localhost:8080/users/{id}

# Update
curl -X PATCH http://localhost:8080/users/{id} \
  -H "Content-Type: application/json" \
  -d '{"name":"John Updated"}'

# Delete
curl -X DELETE http://localhost:8080/users/{id}
```

*Thank you!*
