# Role-Based Access Control (RBAC) in React

## 1. Project Overview

This project demonstrates how to implement **Role-Based Access Control (RBAC)** in a React application using React Router.

We extend the Employee Management application (v2) with role-based permissions so that different users can access different features depending on their roles.

### Roles

| Role | Permissions |
|---|---|
| ADMIN | View employees and add employees |
| EMPLOYEE | View employees only |

## 2. Authentication vs Authorization

These are two different security concepts.

| Concept | Meaning | Example |
|---|---|---|
| Authentication | Verifies who the user is | Zahid successfully