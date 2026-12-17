How the request flows
For example, when ADMIN updates an employee:
1. User clicks Edit in React.
2. EmployeeForm collects the updated details.
3. EmployeePage calls updateEmployee().
4. api.js attaches the JWT from Session Storage.
5. Spring Security validates the JWT and checks authorization.
6. Employee Controller handles the PUT request.
7. Spring Data JPA updates the MySQL record.
8. React fetches the employee list again.

Important architectural distinction:
- React controls the user interface.
- Spring Boot owns the business logic and security enforcement.
- MySQL stores the persistent data.
- JWT establishes the authenticated identity of the user.

2. API documentation
Base URL:
    http://localhost:8080

Authentication API
Login
Property	Value
Method	POST
Endpoint	/api/auth/login
Authentication	Not required
Content-Type	application/json

Request:
    {
        "username": "admin",
        "password": "admin123"
    }

Response structure:
    {
        "token": "<JWT_TOKEN>",
        "username": "admin",
        "role": "ADMIN"
    }

Employee APIs
All employee endpoints require a valid JWT.
Operation	Method	Endpoint	ADMIN	EMPLOYEE
Get all employees	GET	/api/employees	Yes	Yes
Get employee by ID	GET	/api/employees/{id}	Yes	Yes
Create employee	POST	/api/employees	Yes	No
Update employee	PUT	/api/employees/{id}	Yes	No
Delete employee	DELETE	/api/employees/{id}	Yes	No

Create employee
POST /api/employees

Request:
    {
  "name": "Rahul",
  "department": "IT"
}

Expected response: 201 Created (based on our backend implementation).
Update employee
PUT /api/employees/{id}

Example:
    PUT /api/employees/3

Request:
{
  "name": "Rahul",
  "department": "Engineering"
}

Delete employee
DELETE /api/employees/{id}

Example:
DELETE /api/employees/3


Expected response: 204 No Content.
Get employee by ID
GET /api/employees/{id}

Example:
GET /api/employees/3

Common HTTP status codes
Status	Meaning
200	Request successful
201	Resource created
204	Resource deleted; no response body
400	Bad request
401	Authentication required or invalid
403	Authenticated but not authorized
404	Resource not found
500	Internal server error

JWT authorization header
For protected APIs:
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json


3. Setup instructions
These instructions assume your Windows development environment.
Prerequisites
Software	Purpose
Java JDK	Spring Boot
Maven	Backend build
Node.js and npm	React frontend
MySQL Server	Database
MySQL Workbench	Database management
VS Code	Development environment
Postman	API testing

Your project uses:
- Java + Spring Boot
- React + Vite
- MySQL
- Spring Security + JWT
- Spring Data JPA / Hibernate
- Fetch API

Step 1: Database setup
Open MySQL Workbench and execute:
CREATE DATABASE employee_db;


The application connects using the database configuration in application.properties.
Step 2: Backend setup
Backend location:
D:\React_Workspace\React\employee-management


Open:

src/main/resources/application.properties

Configure:
    spring.application.name=employee-management

    server.port=8080

    spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
    spring.datasource.username=root
    spring.datasource.password=YOUR_MYSQL_PASSWORD

    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true

    jwt.secret=${JWT_SECRET}
    jwt.expiration=3600000  

Set your JWT secret in PowerShell before starting Spring Boot:
$env:JWT_SECRET = "YOUR_BASE64_ENCODED_SECRET"


Use a securely generated secret of sufficient length; don't commit it to Git.

Start the backend:
mvn spring-boot:run


Backend URL:
http://localhost:8080


The DataInitializer creates the initial users when the application starts.
Username	Password	Role
admin	admin123	ADMIN
john	john123	EMPLOYEE

These are development credentials. Change them before deploying the application.
Step 3: Frontend setup
Frontend location:
D:\React_Workspace\React\employee-management-ui


Open a separate terminal:
npm install


Start React:
npm run dev


Frontend URL:
http://localhost:5173

Step 4: Verify the application
1. Open http://localhost:5173.
2. Login using ADMIN credentials.
3. Create an employee.
4. Edit the employee.
5. Delete the employee.
6. Logout.
7. Login as EMPLOYEE.
8. Verify that the employee list is visible but mutation controls are hidden.