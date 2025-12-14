# Brief Intro

Hi, I am Rafi. I was given the task on 3rd of decemeber.
I couldnt complete this right away due to some commitments.
I have done most of the work. I have completed the unit testing 
but did not do integration testing as I am not aware of that. Please check 
and evaluate and you can ask me question regarding any code in this project.


# Task Management API

A RESTful API for managing tasks with JWT-based authentication, built with Spring Boot.

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Authentication](#authentication)
- [API Endpoints](#api-endpoints)
- [Testing](#testing)
- [Database](#database)

## ✨ Features

- User registration and authentication with JWT tokens
- Secure password hashing with BCrypt
- Complete CRUD operations for tasks
- Task filtering by status and priority
- User-specific task isolation (authorization)
- Input validation with proper error messages
- Interactive API documentation with Swagger UI
- H2 in-memory database for easy setup

## 🛠 Tech Stack

- **Java 8**
- **Spring Boot 2.7.18**
    - Spring Web
    - Spring Data JPA
    - Spring Security
    - Spring Validation
- **JWT (JSON Web Tokens)** - io.jsonwebtoken v0.11.5
- **H2 Database** - In-memory database
- **SpringDoc OpenAPI** - API documentation (Swagger UI)
- **Maven** - Build tool

## 📦 Prerequisites

- Java 8 or higher
- Maven 3.6+
- Any IDE (IntelliJ IDEA, Eclipse, VS Code)

## 🚀 Installation & Setup

### 1. Clone the repository

```bash
git clone https://github.com/RafiAhmedMangrio/FuseCode.git
```

### 2. Build the project

```bash
mvn clean install
```

This will:
- Download all dependencies
- Compile the code
- Run tests (if available)
- Create the executable JAR file

### 3. Configure application (optional)

The application comes with default configuration in `src/main/resources/application.properties`:

```properties
# Server Configuration
spring.application.name=FuseCode
server.port=8080

# H2 Database
spring.h2.console.path=/h2-console
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=admin_viewer
spring.datasource.password=password

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.sql.init.mode=always

# JWT Configuration
jwt.secret=5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437
jwt.expiration=86400000
```

**Note**: In production, change the JWT secret to a strong, random value and use environment variables.

## ▶️ Running the Application

### Using Maven

```bash
mvn spring-boot:run
```

### Using the JAR file

```bash
java -jar target/FuseCode-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

Once the application is running, you can access:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

The Swagger UI provides an interactive interface to explore and test all API endpoints.

### Using Swagger UI

1. Open http://localhost:8080/swagger-ui.html in your browser
2. Register a user using `POST /auth/register`
3. Login using `POST /auth/login` and copy the JWT token
4. Click the **"Authorize"** button (🔒 icon at top right)
5. Paste your token and click "Authorize"
6. Now you can test all protected endpoints directly from the browser!

## 🔐 Authentication

This API uses JWT (JSON Web Tokens) for authentication.

### Authentication Flow

1. **Register** a new user via `POST /auth/register`
2. **Login** with credentials via `POST /auth/login` to receive a JWT token
3. **Include the token** in the `Authorization` header for all protected endpoints:
   ```
   Authorization: Bearer <your-jwt-token>
   ```

### Token Expiration

- JWT tokens expire after **24 hours** (86400000 ms)
- After expiration, you need to login again to get a new token

## 🔌 API Endpoints

### Authentication Endpoints

#### Register User

```bash
POST /auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "secure123"
}
```

**Response (200 OK):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "name": "John Doe",
  "email": "john@example.com",
  "createdAt": "2024-12-13 10:30:00"
}
```

#### Login

```bash
POST /auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "secure123"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "name": "John Doe",
    "email": "john@example.com",
    "createdAt": "2024-12-13 10:30:00"
  }
}
```

---

### Task Endpoints (Require Authentication)

All task endpoints require the `Authorization: Bearer <token>` header.

#### Create Task

```bash
POST /tasks
Authorization: Bearer <your-jwt-token>
Content-Type: application/json

{
  "title": "Complete project",
  "description": "Finish the task management API",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2024-12-31T23:59:59Z"
}
```

**Response (201 Created):**
```json
{
  "id": "1",
  "title": "Complete project",
  "description": "Finish the task management API",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2024-12-31 23:59:59",
  "createdAt": "2024-12-13 10:30:00",
  "updatedAt": "2024-12-13 10:30:00"
}
```

#### Get All Tasks

```bash
GET /tasks
Authorization: Bearer <your-jwt-token>
```

**Optional Query Parameters:**
- `status` - Filter by status (PENDING, IN_PROGRESS, COMPLETED)
- `priority` - Filter by priority (LOW, MEDIUM, HIGH)

**Examples:**
```bash
# Get all tasks
GET /tasks

# Get only pending tasks
GET /tasks?status=PENDING

# Get high priority tasks
GET /tasks?priority=HIGH

# Get pending high priority tasks
GET /tasks?status=PENDING&priority=HIGH
```

**Response (200 OK):**
```json
{
  "items": [
    {
      "id": "1",
      "title": "Complete project",
      "description": "Finish the task management API",
      "status": "PENDING",
      "priority": "HIGH",
      "dueDate": "2024-12-31 23:59:59",
      "createdAt": "2024-12-13 10:30:00",
      "updatedAt": "2024-12-13 10:30:00"
    }
  ],
  "total": 1
}
```

#### Get Task by ID

```bash
GET /tasks/{id}
Authorization: Bearer <your-jwt-token>
```

**Example:**
```bash
GET /tasks/1
Authorization: Bearer <your-jwt-token>
```

**Response (200 OK):**
```json
{
  "id": "1",
  "title": "Complete project",
  "description": "Finish the task management API",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2024-12-31 23:59:59",
  "createdAt": "2024-12-13 10:30:00",
  "updatedAt": "2024-12-13 10:30:00"
}
```

**Error Response (404 Not Found):**
```json
{
  "error": "Task not found with id: 1"
}
```

#### Update Task (Partial Update)

```bash
PATCH /tasks/{id}
Authorization: Bearer <your-jwt-token>
Content-Type: application/json

{
  "title": "Updated title",
  "status": "IN_PROGRESS"
}
```

**Note**: Only include the fields you want to update. All fields are optional.

**Response (200 OK):**
```json
{
  "id": "1",
  "title": "Updated title",
  "description": "Finish the task management API",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2024-12-31 23:59:59",
  "createdAt": "2024-12-13 10:30:00",
  "updatedAt": "2024-12-13 11:45:00"
}
```

#### Delete Task

```bash
DELETE /tasks/{id}
Authorization: Bearer <your-jwt-token>
```

**Example:**
```bash
DELETE /tasks/1
Authorization: Bearer <your-jwt-token>
```

**Response (204 No Content)**

---

## 📝 Complete cURL Examples

### 1. Register a new user

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "secure123"
  }'
```

### 2. Login and get JWT token

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "secure123"
  }'
```

**Copy the token from the response for the next requests!**

### 3. Create a task

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE" \
  -d '{
    "title": "Complete project",
    "description": "Finish the task management API",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2024-12-31T23:59:59Z"
  }'
```

### 4. Get all tasks

```bash
curl -X GET http://localhost:8080/tasks \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
```

### 5. Get tasks by status

```bash
curl -X GET "http://localhost:8080/tasks?status=PENDING" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
```

### 6. Get task by ID

```bash
curl -X GET http://localhost:8080/tasks/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
```

### 7. Update a task

```bash
curl -X PATCH http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE" \
  -d '{
    "status": "IN_PROGRESS"
  }'
```

### 8. Delete a task

```bash
curl -X DELETE http://localhost:8080/tasks/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
```

---

## 🧪 Testing

### Run all tests

```bash
mvn test
```

### Run tests with coverage

```bash
mvn test jacoco:report
```

Coverage report will be available at: `target/site/jacoco/index.html`

---

## 💾 Database

This application uses **H2 in-memory database** for easy development and testing.

### Access H2 Console

1. Start the application
2. Open browser and go to: http://localhost:8080/h2-console
3. Use these credentials:
    - **JDBC URL**: `jdbc:h2:mem:testdb`
    - **Username**: `admin_viewer`
    - **Password**: `password`

### Database Schema

The application automatically creates these tables:

**users**
- `id` (UUID, Primary Key)
- `name` (VARCHAR)
- `email` (VARCHAR, Unique)
- `password_hash` (VARCHAR)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

**tasks**
- `id` (BIGINT, Primary Key, Auto-increment)
- `user_id` (UUID, Foreign Key → users.id)
- `title` (VARCHAR, Not Null)
- `description` (TEXT)
- `status` (VARCHAR - PENDING, IN_PROGRESS, COMPLETED)
- `priority` (VARCHAR - LOW, MEDIUM, HIGH)
- `due_date` (TIMESTAMP)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

**Indexes:**
- `idx_user_status` on (user_id, status)
- `idx_user_duedate` on (user_id, due_date)

---

## 🔒 Security Features

- **Password Hashing**: All passwords are hashed using BCrypt before storing
- **JWT Authentication**: Stateless authentication using JSON Web Tokens
- **Authorization**: Users can only access their own tasks
- **Input Validation**: All inputs are validated before processing
- **SQL Injection Protection**: JPA/Hibernate provides protection against SQL injection
- **CSRF Protection**: Disabled for stateless REST API (JWT-based)

---

## 📊 Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request successful |
| 201 | Created - Resource created successfully |
| 204 | No Content - Resource deleted successfully |
| 400 | Bad Request - Invalid input data |
| 401 | Unauthorized - Missing or invalid JWT token |
| 404 | Not Found - Resource not found |
| 500 | Internal Server Error - Something went wrong |

---

## 🐛 Common Issues & Solutions

### Issue: "Port 8080 is already in use"

**Solution**: Either stop the process using port 8080, or change the port in `application.properties`:
```properties
server.port=8081
```

### Issue: "Invalid JWT token"

**Solution**:
- Make sure you're using the latest token from `/auth/login`
- Check if the token has expired (24 hours)
- Ensure you're including `Bearer ` prefix in the Authorization header

### Issue: "Task not found" when accessing your own task

**Solution**: Make sure you're logged in as the same user who created the task. Users can only access their own tasks.

---

## 🚀 Future Enhancements

- [ ] PostgreSQL support for production
- [ ] Task categories/tags
- [ ] Task comments and attachments
- [ ] Email notifications for due tasks
- [ ] Task sharing between users
- [ ] Search functionality
- [ ] Pagination for task list
- [ ] Rate limiting
- [ ] Refresh tokens

---

## 👥 Contributors

- FuseCode Team

---

## 📄 License

This project is created as a practical exercise for software engineering assessment.

---

## 📧 Support

For questions or issues, please contact: support@fusecode.com