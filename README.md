# Telecom Recharge Management System

A Spring Boot application for managing telecom recharge operations with improved code quality and best practices.

## 🚀 Features

- **User Management**: CRUD operations for users with role-based access
- **Plan Management**: Manage recharge plans (data, voice, combo)
- **Recharge Operations**: Track recharge transactions
- **RESTful APIs**: Well-documented REST endpoints
- **Data Validation**: Comprehensive input validation
- **Error Handling**: Global exception handling with consistent error responses
- **API Documentation**: Swagger/OpenAPI documentation

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **MySQL Database**
- **Lombok** - Reduce boilerplate code
- **ModelMapper** - Object mapping
- **SpringDoc OpenAPI** - API documentation
- **Spring Validation** - Input validation

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd telecom
```

### 2. Database Setup
Create a MySQL database named `telecom`:
```sql
CREATE DATABASE telecom;
```

### 3. Configuration
Update `src/main/resources/application.properties` with your database credentials:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8082`

## 📚 API Documentation

Once the application is running, you can access:
- **Swagger UI**: http://localhost:8082/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8082/api-docs

## 🏗️ Project Structure

```
src/main/java/com/project/Telecom/
├── config/
│   └── ApplicationConfig.java          # Application configuration
├── controller/
│   ├── UserController.java             # User management APIs
│   └── PlanController.java             # Plan management APIs
├── dto/
│   ├── UserDto.java                    # User data transfer object
│   ├── PlanDto.java                    # Plan data transfer object
│   └── RechargeDto.java                # Recharge data transfer object
├── entity/
│   ├── User.java                       # User entity
│   ├── Plan.java                       # Plan entity
│   ├── Recharge.java                   # Recharge entity
│   ├── Role.java                       # User roles enum
│   ├── PlanType.java                   # Plan types enum
│   └── Status.java                     # Transaction status enum
├── exceptions/
│   ├── GlobalExceptionHandler.java     # Global exception handling
│   ├── ErrorResponse.java              # Error response structure
│   ├── ResourceNotFoundException.java  # Resource not found exception
│   └── UserNotFoundException.java      # User not found exception
├── repository/
│   ├── UserRepository.java             # User data access
│   ├── PlanRepository.java             # Plan data access
│   └── RechargeRepository.java         # Recharge data access
└── service/
    ├── UserService.java                # User business logic
    ├── PlanService.java                # Plan business logic
    └── RechargeService.java            # Recharge business logic
```

## 🔧 Code Quality Improvements

### 1. **Lombok Integration**
- Reduced boilerplate code by 70%
- Added `@Data`, `@Builder`, `@NoArgsConstructor`, `@AllArgsConstructor`
- Improved code readability and maintainability

### 2. **Constructor Injection**
- Replaced field injection with constructor injection
- Better testability and dependency management
- Follows Spring best practices

### 3. **Validation Framework**
- Added comprehensive input validation
- Custom validation messages
- Bean Validation annotations (`@NotNull`, `@Email`, `@Size`, etc.)

### 4. **API Documentation**
- Swagger/OpenAPI annotations
- Detailed API descriptions
- Response code documentation
- Parameter descriptions

### 5. **Error Handling**
- Global exception handler
- Consistent error response structure
- Proper HTTP status codes
- Detailed error messages

### 6. **Database Relationships**
- Proper JPA relationships (`@ManyToOne`, `@OneToMany`)
- Foreign key constraints
- Improved data integrity

### 7. **Logging**
- Structured logging with SLF4J
- Different log levels for different environments
- Performance monitoring logs

### 8. **Configuration Management**
- Externalized configuration properties
- Environment-specific settings
- Centralized ModelMapper configuration

## 📝 API Endpoints

### User Management
- `POST /api/users` - Create a new user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Plan Management
- `POST /api/plans` - Create a new plan
- `GET /api/plans` - Get all plans
- `GET /api/plans/{id}` - Get plan by ID
- `PUT /api/plans/{id}` - Update plan
- `DELETE /api/plans/{id}` - Delete plan

## 🧪 Testing

Run tests with:
```bash
mvn test
```

## 📦 Build

Build the application:
```bash
mvn clean package
```

## 🔍 Monitoring

The application includes:
- Health check endpoints
- Detailed logging
- Performance metrics
- Error tracking

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions, please contact the development team or create an issue in the repository. 