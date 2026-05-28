# Project Structure Guide

## Directory Layout

```
tender-management-system/
│
├── .github/
│   └── copilot-instructions.md         # AI assistant instructions
│
├── frontend/                            # Angular 18 Application
│   ├── src/
│   │   ├── app/
│   │   │   ├── auth/                   # Authentication module
│   │   │   │   ├── components/
│   │   │   │   │   ├── login/
│   │   │   │   │   └── register/
│   │   │   │   └── auth.module.ts
│   │   │   │
│   │   │   ├── admin/                  # Admin dashboard
│   │   │   │   └── admin.module.ts
│   │   │   │
│   │   │   ├── client/                 # Client/Tender Publisher dashboard
│   │   │   │   └── client.module.ts
│   │   │   │
│   │   │   ├── bidder/                 # Bidder dashboard
│   │   │   │   ├── components/
│   │   │   │   │   └── dashboard/
│   │   │   │   └── bidder.module.ts
│   │   │   │
│   │   │   ├── core/                   # Core services and utilities
│   │   │   │   ├── services/
│   │   │   │   │   └── auth.service.ts
│   │   │   │   ├── guards/
│   │   │   │   │   └── auth.guard.ts
│   │   │   │   ├── interceptors/
│   │   │   │   │   ├── auth.interceptor.ts
│   │   │   │   │   └── error.interceptor.ts
│   │   │   │   └── models/
│   │   │   │
│   │   │   ├── shared/                 # Shared components and utilities
│   │   │   │   ├── components/
│   │   │   │   ├── directives/
│   │   │   │   ├── pipes/
│   │   │   │   └── shared.module.ts
│   │   │   │
│   │   │   ├── app.component.ts
│   │   │   ├── app.module.ts
│   │   │   └── app-routing.module.ts
│   │   │
│   │   ├── assets/                     # Static assets
│   │   │   ├── images/
│   │   │   ├── icons/
│   │   │   └── fonts/
│   │   │
│   │   ├── styles/
│   │   │   └── tailwind.css
│   │   │
│   │   ├── environments/
│   │   │   ├── environment.ts
│   │   │   └── environment.prod.ts
│   │   │
│   │   ├── index.html
│   │   ├── main.ts
│   │   └── styles.scss
│   │
│   ├── angular.json
│   ├── package.json
│   ├── tsconfig.json
│   ├── tailwind.config.js
│   ├── SETUP_GUIDE.md
│   └── Dockerfile
│
├── backend/                             # Spring Boot Application
│   ├── src/
│   │   └── main/
│   │       ├── java/com/tender/
│   │       │   ├── TenderManagementApplication.java  # Main app class
│   │       │   │
│   │       │   ├── entity/              # JPA Entities
│   │       │   │   ├── User.java
│   │       │   │   ├── Tender.java
│   │       │   │   ├── Bid.java
│   │       │   │   ├── Notification.java
│   │       │   │   ├── Category.java
│   │       │   │   └── AuditLog.java
│   │       │   │
│   │       │   ├── dto/                 # Data Transfer Objects
│   │       │   │   ├── UserDTO.java
│   │       │   │   ├── TenderDTO.java
│   │       │   │   ├── BidDTO.java
│   │       │   │   ├── NotificationDTO.java
│   │       │   │   ├── AuthRequestDTO.java
│   │       │   │   ├── AuthResponseDTO.java
│   │       │   │   └── ApiResponseDTO.java
│   │       │   │
│   │       │   ├── repository/          # Spring Data Repositories
│   │       │   │   ├── UserRepository.java
│   │       │   │   ├── TenderRepository.java
│   │       │   │   ├── BidRepository.java
│   │       │   │   ├── CategoryRepository.java
│   │       │   │   ├── NotificationRepository.java
│   │       │   │   └── AuditLogRepository.java
│   │       │   │
│   │       │   ├── service/             # Business Logic
│   │       │   │   ├── UserService.java
│   │       │   │   ├── TenderService.java
│   │       │   │   ├── BidService.java
│   │       │   │   ├── NotificationService.java
│   │       │   │   └── DataInitializer.java
│   │       │   │
│   │       │   ├── controller/          # REST Endpoints
│   │       │   │   ├── AuthController.java
│   │       │   │   ├── TenderController.java
│   │       │   │   ├── BidController.java
│   │       │   │   ├── NotificationController.java
│   │       │   │   ├── AdminController.java
│   │       │   │   └── UserController.java
│   │       │   │
│   │       │   ├── security/            # Security & JWT
│   │       │   │   ├── JwtTokenProvider.java
│   │       │   │   ├── JwtAuthenticationFilter.java
│   │       │   │   └── UserPrincipal.java
│   │       │   │
│   │       │   ├── config/              # Spring Configuration
│   │       │   │   ├── SecurityConfig.java
│   │       │   │   ├── JwtAuthenticationEntryPoint.java
│   │       │   │   └── SwaggerConfig.java
│   │       │   │
│   │       │   ├── exception/           # Exception Handling
│   │       │   │   ├── ResourceNotFoundException.java
│   │       │   │   ├── UnauthorizedException.java
│   │       │   │   ├── BadRequestException.java
│   │       │   │   └── GlobalExceptionHandler.java
│   │       │   │
│   │       │   └── util/                # Utility Classes
│   │       │       └── (utility classes)
│   │       │
│   │       └── resources/
│   │           └── application.yml      # Configuration
│   │
│   ├── pom.xml                          # Maven dependencies
│   ├── SETUP_GUIDE.md
│   └── Dockerfile
│
├── database/                            # Database Scripts
│   ├── schema.sql                       # Table definitions
│   ├── initial-data.sql                 # Sample data
│   └── procedures.sql                   # Stored procedures (optional)
│
├── docs/                                # Documentation
│   ├── API-DOCUMENTATION.md
│   ├── DATABASE-SCHEMA.md
│   ├── ER-DIAGRAM.md
│   ├── DEPLOYMENT.md
│   └── PROJECT-STRUCTURE.md
│
├── .gitignore
├── docker-compose.yml                   # Docker composition
├── README.md                            # Main documentation
└── copilot-instructions.md              # Copilot guidance

```

## Frontend Architecture

### Module Structure
- **AuthModule**: Handles authentication (login, register)
- **AdminModule**: Admin dashboard features
- **ClientModule**: Client/publisher features
- **BidderModule**: Bidder/user features
- **CoreModule**: Singleton services, guards, interceptors
- **SharedModule**: Reusable components, directives, pipes

### Component Hierarchy
```
App
├── Auth (public)
│   ├── Login
│   └── Register
├── Admin (protected)
│   ├── Dashboard
│   ├── Users Management
│   ├── Tenders Management
│   └── Analytics
├── Client (protected)
│   ├── Dashboard
│   ├── Tender Management
│   └── Bid Management
└── Bidder (protected)
    ├── Dashboard
    ├── Tender Browse
    ├── Bid Management
    └── Notifications
```

## Backend Architecture

### Layered Architecture
1. **Controller Layer**: REST endpoints
2. **Service Layer**: Business logic
3. **Repository Layer**: Data access
4. **Entity Layer**: Domain models
5. **DTO Layer**: Data transfer objects
6. **Security Layer**: JWT, Spring Security
7. **Exception Layer**: Global error handling
8. **Configuration Layer**: Spring beans, security config

### Data Flow
```
HTTP Request
    ↓
[AuthInterceptor] - Add JWT token
    ↓
[Controller] - Route request
    ↓
[Service] - Execute business logic
    ↓
[Repository] - Database operations
    ↓
[Entity] - Domain objects
    ↓
[GlobalExceptionHandler] - Error handling
    ↓
HTTP Response [DTO format]
```

## Technology Stack

### Frontend
- **Framework**: Angular 18+
- **Styling**: Tailwind CSS, Angular Material
- **State Management**: RxJS
- **Charts**: ng2-charts
- **Notifications**: ngx-toastr
- **HTTP**: HttpClientModule

### Backend
- **Framework**: Spring Boot 3.2
- **Security**: Spring Security + JWT
- **ORM**: Spring Data JPA + Hibernate
- **Database**: MySQL 8.0
- **Build**: Maven
- **API Docs**: Swagger/OpenAPI
- **Utilities**: Lombok, Apache Commons

### DevOps
- **Containerization**: Docker
- **Orchestration**: Docker Compose
- **Deployment**: Render, AWS, Azure

## Development Workflow

### Before Starting
1. Clone repository
2. Install dependencies (npm install, mvn clean install)
3. Configure environment variables
4. Set up MySQL database

### During Development
1. Start backend: `mvn spring-boot:run`
2. Start frontend: `ng serve`
3. Access application: http://localhost:4200
4. API documentation: http://localhost:8080/swagger-ui.html

### Build & Deploy
1. Build backend: `mvn clean package`
2. Build frontend: `ng build --prod`
3. Containerize: `docker build`
4. Deploy: `docker-compose up` or cloud platform

## File Naming Conventions

### TypeScript/Angular
- Components: `component-name.component.ts`
- Services: `service-name.service.ts`
- Guards: `guard-name.guard.ts`
- Modules: `module-name.module.ts`
- Models/Interfaces: `model-name.model.ts`

### Java
- Classes: `ClassName.java`
- Interfaces: `IInterfaceName.java`
- Abstract Classes: `AbstractClassName.java`
- Enums: `EnumName.java`

## Best Practices

1. **Component Design**: Single responsibility principle
2. **Service Usage**: Inject via constructor
3. **Error Handling**: Use global exception handler
4. **API Calls**: Use typed observables
5. **Security**: Always validate on both frontend and backend
6. **Database**: Use transactions for critical operations
7. **Logging**: Use SLF4J for structured logging
8. **Testing**: Write unit tests for services

## Support
For questions about project structure, refer to individual component README files or contact support.
