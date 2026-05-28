<!-- Tender Management System - Full Stack Development Instructions -->

# Tender Management System - Development Guide

## Project Overview
A production-level full-stack Tender Management System with Angular 18 frontend and Spring Boot backend. Includes separate dashboards for Admin, Client, and Bidder roles with JWT authentication, MySQL database, and comprehensive features.

## Tech Stack
- **Frontend**: Angular 18+, Angular Material, Tailwind CSS, TypeScript
- **Backend**: Java Spring Boot, Spring Security, Spring Data JPA
- **Database**: MySQL
- **Authentication**: JWT (JSON Web Tokens)
- **API Documentation**: Swagger/OpenAPI

## Project Structure
```
tender-management-system/
├── frontend/              # Angular 18 application
├── backend/               # Spring Boot application
├── database/              # MySQL schema and initialization scripts
├── docs/                  # Documentation
└── README.md              # Main documentation
```

## Development Setup Instructions

### Prerequisites
- Node.js 18+ and npm 9+
- Java JDK 17+
- MySQL 8.0+
- Angular CLI 18
- Maven 3.8+

### Frontend Setup
```bash
cd frontend
npm install
ng serve
# Access at http://localhost:4200
```

### Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
# Access at http://localhost:8080
```

### Database Setup
1. Create MySQL database: `tender_management_system`
2. Run scripts from `database/` folder
3. Default admin credentials will be created automatically

## Key Features

### Admin Dashboard
- User and client management
- Tender and bid management
- System analytics and reports
- Activity logs
- Category management

### Client Dashboard
- Create and manage tenders
- View bids on tenders
- Accept/reject bids
- Chat with bidders
- Download reports

### Bidder Dashboard
- Browse and search tenders
- Place and manage bids
- Track bid status
- Save favorite tenders
- Receive notifications

## Authentication & Security
- JWT token-based authentication
- BCrypt password hashing
- Role-Based Access Control (RBAC)
- Spring Security configuration
- CORS configuration
- Input validation and sanitization

## API Endpoints
Swagger documentation available at: `http://localhost:8080/swagger-ui.html`

## Database Schema
Entities include: User, Tender, Bid, Notification, Category with proper relationships and constraints.

## Default Admin Credentials
- Email: admin@tender.com
- Password: Admin@123

## Build & Deployment
- Frontend: `ng build --prod`
- Backend: `mvn clean package`
- Docker support included
- Environment-based configuration

For detailed setup and development instructions, see individual README files in frontend/ and backend/ directories.
