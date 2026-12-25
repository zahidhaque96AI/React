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

                                        <ProjectController>
ProjectController – testing sequence
------------------------------------
Step	  Operation	                HTTP method	  Endpoint	                            Expected status
1	      Create project	          POST	        /api/projects	                        201

/api/projects?managerId=1

{
    "name": "Secure Team Management",
    "description": "Project for Spring Boot, React and MySQL"
}

2	      Get project by ID	        GET	          /api/projects/{projectId}	            200
3	      Get all projects	        GET	          /api/projects	                        200
4	      Get projects by manager	  GET	          /api/projects/manager/{managerId}	    200
5	      Update project	          PUT	          /api/projects/{projectId}	            200

http://localhost:8080/api/projects/1?managerId=1

6	      Delete project	          DELETE	      /api/projects/{projectId}	            204

TaskController – endpoint sequence
----------------------------------
Step	Operation	                    HTTP method	      Endpoint
1	    Create task	                  POST	            /api/tasks
2	    Get task by ID	              GET	              /api/tasks/{taskId}
3	    Get all tasks	                GET	              /api/tasks
      GET http://localhost:8080/api/tasks?page=0&size=5&sort=title,asc

4	    Get tasks by project	        GET	              /api/tasks/project/{projectId}
      http://localhost:8080/api/tasks/project/1?page=0&size=5

5	    Get tasks assigned to user	  GET	              /api/tasks/assigned-user/{userId}
      GET http://localhost:8080/api/tasks/assigned-user/2?page=0&size=5
      
6	    Update task	                  PATCH	            /api/tasks/{taskId}
7	    Assign user	                  PATCH	            /api/tasks/{taskId}/assign
8	    Update task status	          PATCH	            /api/tasks/{taskId}/status
9	    Delete task	                  DELETE	          /api/tasks/{taskId}

TaskCommentController – endpoint sequence
-----------------------------------------
Step	Operation	            HTTP method	  Endpoint
1	    Create comment	      POST	        /api/tasks/{taskId}/comments
      http://localhost:8080/api/tasks/2/comments?userId=2
      
2	    Get comment by ID	    GET	          /api/comments/{commentId}
3	    Get comments by task	GET	          /api/tasks/{taskId}/comments
4	    Get comments by user	GET	          /api/users/{userId}/comments
5	    Delete comment	      DELETE	      /api/comments/{commentId}

Exception categories:
---------------------
Exception	                        Example	                        HTTP status
ResourceNotFoundException	      User or project does not exist	404
DuplicateResourceException	      Username already exists	            409
InvalidRequestException	            Invalid business input	            400
MethodArgumentNotValidException	DTO validation failure	            400
HttpMessageNotReadableException	Malformed JSON or invalid enum	400
DataIntegrityViolationException	Database constraint violation	      409
Unexpected Exception	            Unhandled application error	      500

Security Issues Adressed:
-------------------------
Security problem                    Required protection
----------------                    -------------------
Impersonation	                  Trusted authenticated identity
Broken access control	            Endpoint authorization
Vertical privilege escalation	      Role/permission restrictions
Horizontal privilege escalation	Resource ownership checks
IDOR/BOLA	                        Object-level authorization
Data exposure	                  DTOs and response filtering