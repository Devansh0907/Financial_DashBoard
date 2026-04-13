# **Financial Dashboard Backend**

## <u>Overview</u>

This project is a backend system for a financial dashboard application. It provides APIs for managing financial records, user roles, authentication, and aggregated analytics for dashboard visualization.

The system is built using Spring Boot and follows a layered architecture with proper separation of concerns.

---

## <u>Features</u>

### Authentication and Security
- JWT-based authentication  
- Role-based access control (RBAC)  
- Secure password storage using BCrypt  

### User Management
- Create and manage users  
- Assign roles (Admin, Analyst, Viewer)  
- Activate and deactivate users  

### Financial Records Management
- Create, update, delete financial records  
- Track income and expenses  
- Filter records by type, category, and date range  

### Dashboard Analytics
- Total income and expenses  
- Net balance calculation  
- Category-wise aggregation  
- Recent transactions  

---

## <u>Tech Stack</u>

- Java  
- Spring Boot  
- Spring Security  
- JWT (JSON Web Tokens)  
- Spring Data JPA (Hibernate)  
- MySQL  

---

---

## <u>API Endpoints</u>

### Authentication
- POST /auth/register  
- POST /auth/login  

### Users (Admin Only)
- GET /users  
- POST /users  
- PUT /users/{id}  
- DELETE /users/{id}  

### Financial Records
- POST /records  
- GET /records  
- GET /records/{id}  
- PUT /records/{id}  
- DELETE /records/{id}  

### Dashboard
- GET /dashboard/summary  
- GET /dashboard/category-wise  
- GET /dashboard/recent  

---

## <u>Configuration</u>

Update `application.properties`:

