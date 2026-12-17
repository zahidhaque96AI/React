import { apiRequest } from "./api";

// get all the employees
export async function getEmployees() {

    return apiRequest("/api/employees", {
        method: "GET"
    });
}

// create employee
export async function createEmployee(employee) {

    return apiRequest("/api/employees", {
        method: 'POST',
        body: JSON.stringify(employee)
    });
}

// update employee based on ID
export async function updateEmployee(id, employee) {

    return apiRequest(`/api/employees/${id}`, {
        method: 'PUT',
        body: JSON.stringify(employee)
    })
    
}

// Delete employee based on ID
export async function deleteEmployee(id) {
    
    return apiRequest(`/api/employees/${id}`, {
        method: "DELETE"
    });
}