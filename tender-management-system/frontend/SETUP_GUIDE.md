# Frontend Setup Guide

## Prerequisites
- Node.js 18 or higher
- npm 9 or higher
- Angular CLI 18

## Installation Steps

### 1. Install Node Packages
```bash
cd frontend
npm install
```

### 2. Configure API Endpoint
Edit `src/environments/environment.ts`:
```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'
};
```

### 3. Start Development Server
```bash
ng serve
# or
npm start
```

Application will run on `http://localhost:4200`

## Build for Production
```bash
ng build --prod
# Output will be in dist/ directory
```

## Angular Project Structure

```
src/app/
├── auth/                 # Authentication module (login, register)
├── admin/                # Admin dashboard
├── client/               # Client dashboard
├── bidder/               # Bidder dashboard
├── core/                 # Services, guards, interceptors
│   ├── services/
│   ├── guards/
│   └── interceptors/
├── shared/               # Shared components, directives
└── assets/               # Images, icons, fonts
```

## Key Features

### Authentication
- Login and Register pages
- JWT token management
- Route guards for protected pages
- Auto-logout on token expiry

### Admin Dashboard
- User management
- Tender oversight
- Block/Unblock users
- System analytics

### Client Dashboard
- Create tenders
- Manage bids
- Chat with bidders
- Track tender status

### Bidder Dashboard
- Browse tenders
- Place and manage bids
- Track bid status
- Save favorite tenders

## Styling

### Tailwind CSS
The project uses Tailwind CSS for styling. Main styles are in:
- `src/styles/tailwind.css`
- `tailwind.config.js`

### Angular Material
Material components are used for:
- Forms
- Tables
- Navigation
- Dialogs
- Notifications

## Services

### Auth Service (`src/app/core/services/auth.service.ts`)
- User registration
- Login/Logout
- Token management
- Current user state

### Interceptors
- **Auth Interceptor**: Adds JWT token to requests
- **Error Interceptor**: Handles error responses

## Environment Configuration

### Development
```bash
ng serve
# API: http://localhost:8080/api
```

### Production
```bash
ng build --configuration production
# API: https://api.tendermanagement.com/api
```

## Testing
```bash
ng test
```

## Linting
```bash
ng lint
```

## E2E Testing
```bash
ng e2e
```

## Docker Build
```bash
docker build -t tender-management-frontend .
docker run -p 4200:4200 tender-management-frontend
```

## Demo Credentials

### Admin
- Email: admin@tender.com
- Password: Admin@123

### Test Bidder
- Email: john.dev@example.com
- Password: (created during registration)

### Test Client
- Email: client@techcorp.com
- Password: (created during registration)

## Troubleshooting

### Port 4200 already in use
```bash
ng serve --port 4300
```

### Node modules issue
```bash
rm -rf node_modules package-lock.json
npm install
```

### CORS errors
- Ensure backend is running on port 8080
- Check CORS configuration in backend SecurityConfig
- Verify API URL in environment.ts

### API connection issues
```typescript
// Check API URL in environment.ts
console.log(environment.apiUrl);
```

## Performance Tips
1. Enable production mode: `ng build --prod`
2. Implement lazy loading for feature modules
3. Use OnPush change detection strategy
4. Implement virtual scrolling for large lists
5. Use trackBy in *ngFor loops

## Browser Support
- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Support
For issues or questions, refer to the documentation or contact support.
