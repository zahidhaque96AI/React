Prerequisite

INSERT INTO roles (name)
VALUES
    ('ADMIN'),
    ('MANAGER'),
    ('EMPLOYEE');

                                    <UserController>
Test 1: Create User
-------------------
POST
URL: http://localhost:8080/api/users

CONTENT-TYPE application/json

Body
{
  "username": "zahid",
  "email": "zahid@example.com",
  "password": "zahid@123",
  "roleName": "EMPLOYEE"
}

Test 2: Get user by ID
----------------------
GET
http://localhost:8080/api/users/1

Test 3: Get user by username
----------------------------
GET
http://localhost:8080/api/users/username/john

Test 4: Get all users
---------------------
GET
http://localhost:8080/api/users?page=0&size=5&sort=username,asc

Test 5: Update user
-------------------
PUT
http://localhost:8080/api/users/1

CONTENT-TYPE  application/json

{
  "username": "zahid_updated",
  "email": "zahid.updated@example.com"
}

Test 6: Disable user
--------------------
PATCH
http://localhost:8080/api/users/1/disable


Test 7: Enable user
-------------------
PATCH
http://localhost:8080/api/users/1/enable

Test 8: Assign another role
---------------------------
PATCH
http://localhost:8080/api/users/1/roles

CONTENT-TYPE   application/json

Body
{
  "roleName": "MANAGER"
}

SELECT u.username, r.name
FROM users u
JOIN user_roles ur ON u.id = ur.user_id
JOIN roles r ON r.id = ur.role_id
WHERE u.id = 1;

Test 9: Delete user
-------------------
DELETE
http://localhost:8080/api/users/1