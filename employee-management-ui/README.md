# React + Vite

This template provides a minimal setup to get React working in Vite with HMR and some ESLint rules.

Currently, two official plugins are available:

- [@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react) uses [Babel](https://babeljs.io/) for Fast Refresh
- [@vitejs/plugin-react-swc](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react-swc) uses [SWC](https://swc.rs/) for Fast Refresh

## Expanding the ESLint configuration

If you are developing a production application, we recommend using TypeScript with type-aware lint rules enabled. Check out the [TS template](https://github.com/vitejs/vite/tree/main/packages/create-vite/template-react-ts) for information on how to integrate TypeScript and [`typescript-eslint`](https://typescript-eslint.io) in your project.


# Employee Management System

A full-stack Employee Management System built using **React, Spring Boot, Spring Security, JWT Authentication, Spring Data JPA, and MySQL**.

The application provides secure authentication, role-based authorization, and employee management through REST APIs.

## Features

### Authentication and Security
- JWT-based authentication.
- Login and logout functionality.
- Token storage using browser Session Storage.
- Protected React routes.
- Role-based authorization.
- ADMIN and EMPLOYEE roles.
- Spring Security enforcement on backend APIs.

### Employee Management
- View all employees.
- View employee details by ID.
- Create employees.
- Update employee details.
- Delete employees.
- Confirmation dialog before deletion.
- Loading and error handling.

### Frontend
- React functional components.
- React Hooks (`useState`, `useEffect`, `useContext`).
- React Context API for authentication state.
- React Router for navigation.
- Fetch API with async/await.
- Centralized API service.
- Centralized error handling.
- Reusable EmployeeForm component.

### Backend
- Spring Boot REST APIs.
- Spring Security.
- JWT authentication filter.
- Role-based endpoint authorization.
- Spring Data JPA.
- Hibernate ORM.
- MySQL database.
- Exception handling.

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | React |
| Build Tool | Vite |
| Routing | React Router |
| HTTP Client | Fetch API |
| Backend | Spring Boot |
| Security | Spring Security + JWT |
| Persistence | Spring Data JPA |
| ORM | Hibernate |
| Database | MySQL |
| API Testing | Postman |
| Development | VS Code |

## Architecture

```text
User / Browser
      |
      v
React Application
      |
      +---- AuthContext
      |
      +---- ProtectedRoute
      |
      +---- EmployeePage
      |          |
      |          +---- EmployeeForm
      |
      v
Centralized API Service
      |
      +---- Token Service
      |
      +---- Error Handler
      |
      v
Spring Boot REST API
      |
      v
Spring Security
      |
      v
JWT Authentication Filter
      |
      v
Controller Layer
      |
      v
Service / Business Logic
      |
      v
Spring Data JPA
      |
      v
MySQL Database
```

## Project Structure

### Backend

```text
employee-management/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/employee_management/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── exception/
│       │       ├── repository/
│       │       ├── security/
│       │       └── ...
│       └── resources/
│           └── application.properties
└── pom.xml
```

### Frontend

```text
employee-management-ui/
├── src/
│   ├── api/
│   │   ├── api.js
│   │   ├── authApi.js
│   │   ├── employeeApi.js
│   │   ├── errorHandler.js
│   │   └── tokenService.js
│   ├── components/
│   │   ├── EmployeeForm.jsx
│   │   ├── Navbar.jsx
│   │   └── ProtectedRoute.jsx
│   ├── context/
│   │   └── AuthContext.jsx
│   ├── pages/
│   │   ├── LoginPage.jsx
│   │   └── EmployeePage.jsx
│   ├── App.jsx
│   └── main.jsx
├── package.json
└── vite.config.js
```

## Database Configuration

Create the database:

```sql
CREATE DATABASE employee_db;
```

Configure the database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

The application uses two logical data areas:

- `users` — authentication and role information.
- `employees` — employee business information.

Hibernate manages the entity tables.

## Backend Setup

Navigate to the backend directory:

```bash
cd employee-management
```

Configure the JWT secret as an environment variable.

PowerShell example:

```powershell
$env:JWT_SECRET = "YOUR_BASE64_ENCODED_SECRET"
```

Start the backend:

```bash
mvn spring-boot:run
```

Backend runs at:

```text
http://localhost:8080
```

## Frontend Setup

Navigate to the frontend directory:

```bash
cd employee-management-ui
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Frontend runs at:

```text
http://localhost:5173
```

## Default Development Users

| Username | Password | Role |
|---|---|---|
| admin | admin123 | ADMIN |
| john | john123 | EMPLOYEE |

These credentials are for local development only.

## REST API Documentation

Base URL:

```text
http://localhost:8080
```

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/login` | Authenticate user and obtain JWT |

Example login request:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

### Employee APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/employees` | Get all employees | ADMIN, EMPLOYEE |
| GET | `/api/employees/{id}` | Get employee by ID | ADMIN, EMPLOYEE |
| POST | `/api/employees` | Create employee | ADMIN |
| PUT | `/api/employees/{id}` | Update employee | ADMIN |
| DELETE | `/api/employees/{id}` | Delete employee | ADMIN |

Example employee request:

```json
{
  "name": "Rahul",
  "department": "IT"
}
```

Protected endpoints require:

```http
Authorization: Bearer <JWT_TOKEN>
```

## Security Design

The application uses JWT-based stateless authentication.

1. User submits login credentials.
2. Backend authenticates the user.
3. Backend generates a JWT.
4. React stores the token in Session Storage.
5. Centralized API service attaches the token to protected requests.
6. JWT filter validates the token.
7. Spring Security checks the user's role.
8. Authorized requests reach the controller.

Frontend role-based rendering improves the user experience, but backend authorization remains the actual security boundary.

## Error Handling

The frontend uses a centralized `ApiError` and `handleApiError()` implementation.

Common HTTP statuses:

| Status | Meaning |
|---|---|
| 200 | Success |
| 201 | Created |
| 204 | Deleted |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 500 | Internal Server Error |

## Testing

The application can be tested using:

- Postman for backend REST APIs.
- Chrome Developer Tools for frontend HTTP requests.
- MySQL Workbench for database verification.
- Browser testing for role-based UI and CRUD workflows.

Recommended test scenarios:

1. ADMIN login.
2. EMPLOYEE login.
3. Invalid login credentials.
4. Access protected endpoint without JWT.
5. Access protected endpoint with invalid JWT.
6. ADMIN creates an employee.
7. ADMIN updates an employee.
8. ADMIN deletes an employee.
9. EMPLOYEE attempts to create, update, or delete an employee.
10. Verify database changes.

## Future Enhancements

- Custom React confirmation modal.
- Improved form validation.
- Pagination and sorting.
- Search and filtering.
- Automated frontend and backend tests.
- HttpOnly cookie-based authentication with CSRF protection.
- Deployment to a cloud platform.

## Learning Outcomes

This project demonstrates practical understanding of:

- Full-stack application development.
- REST API integration.
- JWT authentication.
- Role-based authorization.
- React Context API.
- React Router and protected routes.
- Centralized API handling.
- Asynchronous JavaScript.
- Spring Security.
- Spring Data JPA and Hibernate.
- Relational database integration.
- Separation of concerns and reusable components.

## License

This project is intended for learning and demonstration purposes.
