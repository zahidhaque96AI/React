import { apiRequest } from "./api";

export async function getEmployees() {

    return apiRequest("/api/employees", {
        method: "GET"
    });
}