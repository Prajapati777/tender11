# Backend Setup Guide

## Prerequisites
- Java JDK 17 or higher
- Maven 3.8 or higher
- MySQL 8.0 or higher

## Installation Steps

### 1. Database Setup
```bash
# Create MySQL database
mysql -u root -p
CREATE DATABASE tender_management_system;
USE tender_management_system;
source database/schema.sql;
source database/initial-data.sql;
```

### 2. Configure Application
Edit `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/tender_management_system
    username: root
    password: your_password
  mail:
    username: your-email@gmail.com
    password: your-app-password

jwt:
  secret: your-secret-key-here
```

### 3. Build Project
```bash
cd backend
mvn clean install
```

### 4. Run Application
```bash
mvn spring-boot:run
```

The application will run on `http://localhost:8080`

## API Documentation
Access Swagger UI at: `http://localhost:8080/swagger-ui.html`

## Default Admin Credentials
- Email: admin@tender.com
- Password: Admin@123

These credentials are automatically created on first run via CommandLineRunner.

## Environment Variables
```
JWT_SECRET=your-super-secret-key
MAIL_USERNAME=your-email@gmail.com
MAIL_PASSWORD=your-app-password
DATABASE_URL=jdbc:mysql://localhost:3306/tender_management_system
DATABASE_USERNAME=root
DATABASE_PASSWORD=root
```

## Build for Production
```bash
mvn clean package -DskipTests
# JAR file will be created in target/ directory
```

## Docker Build
```bash
docker build -t tender-management-backend .
docker run -p 8080:8080 tender-management-backend
```

## Key Features Implemented
- ✅ JWT Authentication
- ✅ Role-Based Access Control
- ✅ Complete CRUD Operations
- ✅ Bid Management with Automatic Rejection
- ✅ Notification System
- ✅ Global Exception Handling
- ✅ Swagger API Documentation
- ✅ MySQL Database with proper relationships
- ✅ Spring Security Configuration
- ✅ BCrypt Password Hashing

## Troubleshooting

### Connection to MySQL fails
- Ensure MySQL is running: `mysql -u root -p`
- Check credentials in application.yml
- Verify database exists: `SHOW DATABASES;`

### JWT Token errors
- Clear browser storage and re-login
- Check JWT secret is configured correctly
- Verify token format in request header: `Authorization: Bearer <token>`

### Port already in use
```bash
# Change server port in application.yml
server:
  port: 8081
```

## Support
For issues or questions, refer to the documentation or contact support.
