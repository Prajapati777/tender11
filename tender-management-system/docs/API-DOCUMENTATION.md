# API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication
All protected endpoints require JWT token in header:
```
Authorization: Bearer <token>
```

## Response Format
All API responses follow this format:
```json
{
  "success": true,
  "message": "Operation successful",
  "data": {...},
  "statusCode": 200,
  "timestamp": 1234567890
}
```

## Authentication Endpoints

### Register User
**POST** `/auth/register`
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phone": "9876543210",
  "address": "123 Main St",
  "companyName": "Acme Corp"
}
```

### Login
**POST** `/auth/login`
```json
{
  "email": "admin@tender.com",
  "password": "Admin@123"
}
```

Response:
```json
{
  "success": true,
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "refreshToken": "eyJhbGciOiJIUzUxMiJ9...",
    "user": {...}
  }
}
```

### Refresh Token
**POST** `/auth/refresh-token`
```
Headers: Authorization: Bearer <refresh_token>
```

## Tender Endpoints

### Get All Active Tenders
**GET** `/tenders?page=0&size=10&sort=createdAt,desc`

Query Parameters:
- `page` - Page number (0-indexed)
- `size` - Page size
- `sort` - Sort field and direction

Response:
```json
{
  "success": true,
  "data": {
    "content": [...],
    "totalElements": 100,
    "totalPages": 10,
    "currentPage": 0
  }
}
```

### Get Tender by ID
**GET** `/tenders/{id}`

### Get Tenders by Category
**GET** `/tenders/category/{categoryId}?page=0&size=10`

### Create Tender (Client only)
**POST** `/tenders`
```json
{
  "title": "Web Development Project",
  "description": "Build a modern web application",
  "categoryId": 1,
  "budget": 50000,
  "deadline": "2024-12-31T23:59:59",
  "location": "New York"
}
```

### Update Tender
**PUT** `/tenders/{id}`
```json
{
  "title": "Updated Title",
  "budget": 55000
}
```

### Delete Tender
**DELETE** `/tenders/{id}`

### Close Tender
**PUT** `/tenders/{id}/close`

## Bid Endpoints

### Place Bid
**POST** `/bids`
```json
{
  "tenderId": 1,
  "bidAmount": 45000,
  "proposal": "We can complete this in 3 months"
}
```

### Update Bid
**PUT** `/bids/{id}`
```json
{
  "bidAmount": 44000,
  "proposal": "Updated proposal"
}
```

### Get Bids for Tender
**GET** `/bids/tender/{tenderId}?page=0&size=10`

### Get My Bids
**GET** `/bids/my-bids?page=0&size=10`

### Accept Bid
**PUT** `/bids/{id}/accept`

This automatically rejects all other bids for the tender.

## Notification Endpoints

### Get Notifications
**GET** `/notifications?page=0&size=10`

### Get Unread Count
**GET** `/notifications/unread-count`

### Mark as Read
**PUT** `/notifications/{id}/read`

### Mark All as Read
**PUT** `/notifications/mark-all-read`

## Admin Endpoints

### Get All Users
**GET** `/admin/users`

### Get All Bidders
**GET** `/admin/users/bidders`

### Get All Clients
**GET** `/admin/users/clients`

### Block User
**PUT** `/admin/users/{id}/block`

### Unblock User
**PUT** `/admin/users/{id}/unblock`

## User Endpoints

### Get Profile
**GET** `/users/profile`

### Update Profile
**PUT** `/users/profile`
```json
{
  "name": "Updated Name",
  "phone": "9999999999",
  "address": "New Address"
}
```

### Get User by ID
**GET** `/users/{id}`

## Error Responses

### 400 Bad Request
```json
{
  "success": false,
  "message": "Invalid input data",
  "statusCode": 400
}
```

### 401 Unauthorized
```json
{
  "success": false,
  "message": "Unauthorized access",
  "statusCode": 401
}
```

### 403 Forbidden
```json
{
  "success": false,
  "message": "Access denied",
  "statusCode": 403
}
```

### 404 Not Found
```json
{
  "success": false,
  "message": "Resource not found",
  "statusCode": 404
}
```

### 500 Internal Server Error
```json
{
  "success": false,
  "message": "Server error",
  "statusCode": 500
}
```

## Rate Limiting
- Not implemented by default
- Recommended: 100 requests per minute per user

## CORS
Allowed Origins:
- http://localhost:4200
- http://localhost:3000

## Swagger UI
Interactive API documentation available at:
```
http://localhost:8080/swagger-ui.html
```

## Testing with cURL

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@tender.com",
    "password": "Admin@123"
  }'
```

### Get Tenders
```bash
curl -X GET http://localhost:8080/api/tenders \
  -H "Authorization: Bearer <token>"
```

### Create Tender
```bash
curl -X POST http://localhost:8080/api/tenders \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Project",
    "description": "Description",
    "categoryId": 1,
    "budget": 50000,
    "deadline": "2024-12-31T23:59:59",
    "location": "NYC"
  }'
```

## Support
For API issues, contact support or check Swagger documentation.
