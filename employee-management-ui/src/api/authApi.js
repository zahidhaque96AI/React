import { apiRequest } from "./api";

export async function login(credentials) {

    return apiRequest("/api/auth/login", {
        method: "POST",
        body: JSON.stringify(credentials)
    });
}