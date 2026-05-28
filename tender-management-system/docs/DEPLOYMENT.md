# Tender Management System - Deployment Guide

## Prerequisites
- Docker and Docker Compose installed
- Git
- Azure/AWS/Render account (optional)

## Local Deployment with Docker Compose

### 1. Create docker-compose.yml
```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: tender_management_system
    ports:
      - "3306:3306"
    volumes:
      - ./database:/docker-entrypoint-initdb.d
    networks:
      - tender-network

  backend:
    build:
      context: ./backend
      dockerfile: Dockerfile
    ports:
      - "8080:8080"
    depends_on:
      - mysql
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/tender_management_system
      SPRING_DATASOURCE_USERNAME: root
      SPRING_DATASOURCE_PASSWORD: root
    networks:
      - tender-network

  frontend:
    build:
      context: ./frontend
      dockerfile: Dockerfile
    ports:
      - "4200:4200"
    depends_on:
      - backend
    networks:
      - tender-network

networks:
  tender-network:
    driver: bridge
```

### 2. Backend Dockerfile
```dockerfile
FROM maven:3.8-openjdk-17 as builder
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:17-slim
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
```

### 3. Frontend Dockerfile
```dockerfile
FROM node:18-alpine as builder
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=builder /app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/nginx.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

### 4. Run with Docker Compose
```bash
docker-compose up -d
```

Access:
- Frontend: http://localhost:4200
- Backend API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

## Cloud Deployment Options

### Option 1: Render (Recommended for Beginners)

1. **Backend Deployment**
   - Connect GitHub repository
   - Create new Web Service
   - Select Docker image
   - Set environment variables
   - Deploy

2. **Frontend Deployment**
   - Create another Web Service for frontend
   - Configure as static site
   - Deploy

### Option 2: AWS Deployment

1. **Backend on EC2**
   ```bash
   # SSH into EC2 instance
   ssh -i key.pem ec2-user@instance-ip
   
   # Install Java
   sudo yum install java-17-amazon-corretto-devel
   
   # Deploy JAR
   java -jar tender-management-backend.jar
   ```

2. **Frontend on S3 + CloudFront**
   ```bash
   # Build frontend
   npm run build:prod
   
   # Upload to S3
   aws s3 sync dist/tender-management-frontend s3://your-bucket
   
   # Create CloudFront distribution
   ```

3. **Database on RDS**
   - Create RDS MySQL instance
   - Update connection string in application.yml

### Option 3: Azure Deployment

1. **Backend on App Service**
   ```bash
   az appservice plan create --name tenderplan --resource-group mygroup --sku B1
   az webapp create --resource-group mygroup --plan tenderplan --name tender-backend --deployment-container-image-name-user
   ```

2. **Frontend on Static Web Apps**
   ```bash
   az staticwebapp create --name tender-frontend --source . --location westus --app-location dist
   ```

3. **Database on Azure Database for MySQL**

## Environment Variables

### Backend
```
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/tender_management_system
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root
JWT_SECRET=your-secret-key
SPRING_PROFILES_ACTIVE=prod
```

### Frontend
```
NG_APP_API_URL=https://api.yourdomain.com/api
NG_APP_ENV=production
```

## SSL/HTTPS Setup

### Using Let's Encrypt with Nginx
```bash
sudo certbot certonly --standalone -d yourdomain.com
```

### Update nginx.conf
```nginx
server {
    listen 443 ssl;
    server_name yourdomain.com;
    
    ssl_certificate /etc/letsencrypt/live/yourdomain.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/yourdomain.com/privkey.pem;
    
    location / {
        proxy_pass http://frontend:80;
    }
}
```

## Database Backups

### MySQL Backup
```bash
mysqldump -u root -p tender_management_system > backup.sql
```

### Restore Backup
```bash
mysql -u root -p tender_management_system < backup.sql
```

## Monitoring & Logging

### Backend Logs
```bash
docker logs tender-management-backend
```

### View in Real-time
```bash
docker logs -f tender-management-backend
```

## Performance Optimization

1. **Enable caching**
2. **Use CDN for static assets**
3. **Implement database indexing**
4. **Use lazy loading**
5. **Compress images and assets**

## Security Checklist
- [ ] Use HTTPS/SSL
- [ ] Set strong JWT secret
- [ ] Enable CORS for specific domains only
- [ ] Use environment variables for secrets
- [ ] Keep dependencies updated
- [ ] Enable database backups
- [ ] Set up rate limiting
- [ ] Use strong database passwords
- [ ] Enable audit logging
- [ ] Monitor for suspicious activities

## Rollback Procedure
```bash
# If deployment fails
docker-compose down
docker-compose up -d --build
```

## Support
For deployment issues, consult cloud provider documentation or contact support.
