# Tender Management System - Full Stack Application

A comprehensive, enterprise-level Tender Management System built with Angular 18 and Spring Boot. The system enables clients to post tenders, bidders to apply for tenders, and admins to manage the entire platform.

## 🚀 Features

### Admin Dashboard
- ✅ Auto-generated default credentials (admin@tender.com / Admin@123)
- ✅ Complete user management
- ✅ Tender and bid oversight
- ✅ Client verification approval/rejection
- ✅ System analytics and dashboards
- ✅ Activity logs and audit trails
- ✅ Category management
- ✅ User blocking/unblocking

### Client/Tender Publisher Dashboard
- ✅ User registration and authentication
- ✅ Tender creation with document uploads
- ✅ Tender management (update/delete)
- ✅ Bid management and visualization
- ✅ Bidder profile viewing
- ✅ Smart bid acceptance with automatic rejection of others
- ✅ Tender status tracking
- ✅ Chat/messaging with bidders
- ✅ Project completion marking
- ✅ Report generation and downloads

### Bidder/User Dashboard
- ✅ User registration and profile management
- ✅ Resume/document uploads
- ✅ Tender browsing and search
- ✅ Advanced filtering (category, budget, location, deadline)
- ✅ Bid placement and modification
- ✅ Bid withdrawal capability
- ✅ Bid status tracking
- ✅ Real-time notifications
- ✅ Favorite tenders management

## 🛠 Tech Stack

### Frontend
- **Angular 18+** - Framework
- **Angular Material** - UI Components
- **Tailwind CSS** - Styling
- **TypeScript** - Language
- **RxJS** - Reactive programming
- **Framer Motion** - Animations
- **Chart.js** - Analytics

### Backend
- **Java Spring Boot** - Framework
- **Spring Security + JWT** - Authentication & Security
- **Spring Data JPA** - ORM
- **MySQL** - Database
- **Lombok** - Boilerplate reduction
- **Swagger/OpenAPI** - API Documentation
- **Maven** - Build tool

## 📋 Project Structure

```
tender-management-system/
├── frontend/
│   ├── src/
│   │   ├── app/
│   │   │   ├── core/              # Guards, interceptors, services
│   │   │   ├── shared/            # Shared components, directives
│   │   │   ├── admin/             # Admin dashboard
│   │   │   ├── client/            # Client dashboard
│   │   │   ├── bidder/            # Bidder dashboard
│   │   │   └── auth/              # Authentication pages
│   │   ├── assets/
│   │   └── styles/
│   ├── angular.json
│   └── package.json
│
├── backend/
│   ├── src/main/
│   │   ├── java/com/tender/
│   │   │   ├── config/            # Spring configurations
│   │   │   ├── controller/        # REST endpoints
│   │   │   ├── service/           # Business logic
│   │   │   ├── repository/        # Data access
│   │   │   ├── entity/            # JPA entities
│   │   │   ├── dto/               # Data transfer objects
│   │   │   ├── security/          # Security config
│   │   │   ├── exception/         # Custom exceptions
│   │   │   └── util/              # Utility classes
│   │   └── resources/
│   │       └── application.yml    # Configuration
│   └── pom.xml
│
├── database/
│   ├── schema.sql                 # Database schema
│   ├── initial-data.sql           # Sample data
│   └── procedures.sql             # Stored procedures
│
└── docs/
    ├── API-DOCUMENTATION.md
    ├── DATABASE-SCHEMA.md
    ├── ER-DIAGRAM.md
    └── DEPLOYMENT.md
```

## 🔐 Security Features

- **JWT Authentication** - Secure token-based authentication
- **BCrypt Hashing** - Password security
- **Role-Based Authorization** - Admin, Client, Bidder roles
- **CORS Configuration** - Cross-origin security
- **Input Validation** - Frontend and backend
- **SQL Injection Prevention** - Parameterized queries
- **XSS Protection** - Output encoding
- **CSRF Protection** - Token validation
- **Secure Password Reset** - OTP/token-based
- **Session Management** - Timeout and security

## 📦 Database Schema

### Core Entities
- **User** - System users with roles
- **Client** - Tender publishers
- **Tender** - Job postings
- **Bid** - Bid submissions
- **Notification** - System notifications
- **Category** - Tender categories
- **AuditLog** - Activity tracking

### Key Relationships
- One Client → Many Tenders
- One Tender → Many Bids
- One User → Many Bids
- One User → Many Notifications

## 🚀 Getting Started

### Prerequisites
- Node.js 18+
- Java JDK 17+
- MySQL 8.0+
- Maven 3.8+
- Angular CLI 18

### Installation

#### 1. Clone Repository
```bash
git clone <repository-url>
cd tender-management-system
```

#### 2. Frontend Setup
```bash
cd frontend
npm install
npm start
# Opens on http://localhost:4200
```

#### 3. Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
# Runs on http://localhost:8080
```

#### 4. Database Setup
```bash
mysql -u root -p
CREATE DATABASE tender_management_system;
USE tender_management_system;
source ../database/schema.sql;
source ../database/initial-data.sql;
```

## 📚 API Documentation

Interactive Swagger documentation available at:
```
http://localhost:8080/swagger-ui.html
```

### Key API Endpoints

**Authentication**
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `POST /api/auth/refresh-token` - Refresh JWT token
- `POST /api/auth/forgot-password` - Password recovery

**Tenders**
- `GET /api/tenders` - List all tenders
- `POST /api/tenders` - Create tender
- `GET /api/tenders/:id` - Get tender details
- `PUT /api/tenders/:id` - Update tender
- `DELETE /api/tenders/:id` - Delete tender

**Bids**
- `GET /api/tenders/:id/bids` - Get bids for tender
- `POST /api/bids` - Place bid
- `PUT /api/bids/:id` - Update bid
- `DELETE /api/bids/:id` - Withdraw bid
- `PUT /api/bids/:id/accept` - Accept bid (Client)

**Users**
- `GET /api/admin/users` - List all users (Admin)
- `PUT /api/users/:id/block` - Block user (Admin)
- `PUT /api/users/:id/unblock` - Unblock user (Admin)
- `PUT /api/users/profile` - Update own profile

## 🎨 UI/UX Design

### Design Elements
- **Glassmorphism Cards** - Modern card design
- **Animated Backgrounds** - Particle effects
- **Smooth Animations** - Framer Motion
- **Dark/Light Mode** - Theme toggle
- **Responsive Design** - Mobile-first approach
- **Loading Skeletons** - Better UX
- **Toast Notifications** - User feedback
- **Gradient Backgrounds** - Modern aesthetics

## 📊 Analytics & Reporting

### Dashboard Metrics
- Total tenders posted
- Active bids
- Accepted bids
- Revenue statistics
- User engagement
- System activity

### Reports
- Tender performance reports
- Bidder analytics
- Financial reports
- Export to PDF/Excel

## 🔔 Notifications System

- Real-time bid notifications
- Email notifications
- Tender updates
- Bid status changes
- System alerts
- Activity logs

## 🐳 Docker & Deployment

### Docker Support
```bash
# Build Docker images
docker-compose build

# Run with Docker Compose
docker-compose up
```

### Deployment Platforms
- Render
- Railway
- AWS
- Azure
- DigitalOcean

## 📖 Documentation

- [API Documentation](./docs/API-DOCUMENTATION.md)
- [Database Schema](./docs/DATABASE-SCHEMA.md)
- [ER Diagram](./docs/ER-DIAGRAM.md)
- [Deployment Guide](./docs/DEPLOYMENT.md)

## 🔧 Development Workflow

### Frontend Development
```bash
cd frontend
ng generate component components/component-name
ng serve
# HMR enabled for fast development
```

### Backend Development
```bash
cd backend
# Automatic restart with Spring Boot DevTools
mvn spring-boot:run
```

### Testing
```bash
# Frontend tests
ng test

# Backend tests
mvn test
```

## 🚀 Build & Deployment

### Production Build

**Frontend**
```bash
ng build --prod
# Output in dist/ folder
```

**Backend**
```bash
mvn clean package
# JAR file in target/ folder
```

## 📝 Environment Configuration

Create `.env` files for environment-specific settings:

**Frontend** (.env)
```
NG_APP_API_URL=http://localhost:8080/api
NG_APP_ENV=development
```

**Backend** (application.yml)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/tender_management_system
    username: root
    password: your_password
```

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Support

For issues, questions, or suggestions:
- Create an issue on GitHub
- Contact: support@tendermanagement.com

## 🎯 Roadmap

- [ ] WebSocket real-time notifications
- [ ] AI tender recommendations
- [ ] Payment integration
- [ ] Multi-language support
- [ ] Mobile app
- [ ] Advanced analytics
- [ ] Video conferencing integration
- [ ] Automated tender expiry scheduler

---

**Version**: 1.0.0  
**Last Updated**: May 28, 2026  
**Status**: Development
