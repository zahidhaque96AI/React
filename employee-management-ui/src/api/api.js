
import { ApiError } from "./errorHandler";
import { getToken } from "./tokenService";

const BASE_URL = "http://localhost:8080";

export async function apiRequest(endpoint, options = {}) {

    const { headers = {}, body, ...fetchOptions } = options;

    // Retrieve JWT from sessionStorage
    const token = getToken();
    
    const requestHeaders = {
        Accept: "application/json",
        ...(body !== undefined && body !== null
            ? { "Content-Type": "application/json" }
            : {}),
        
        ...(token ?
            { Authorization: `Bearer ${token}` }
            : {}),
            
        ...headers
    };

    let response;

    // Step 1: Send HTTP request.
    try {
        response = await fetch(`${BASE_URL}${endpoint}`, {
            ...fetchOptions,
            headers: requestHeaders,
            body
        });
    } catch (error) {

        // Request cancellation
        if (error.name === "AbortError") {
            throw new ApiError("Request cancelled", {
                type: "abort"
            });
        }

        // Network failure
        throw new ApiError("Network request failed", {
            type: "network"
        });
    }

    // Step 2: Handle response body.
    let data = null;

    if (response.status !== 204) {

        const responseText = await response.text();

        if (responseText) {
            const contentType =
                response.headers.get("content-type") || "";

            if (contentType.includes("json")) {
                try {
                    data = JSON.parse(responseText);
                } catch {
                    throw new ApiError("Invalid JSON response from server", {
                        status: response.status,
                        type: "invalid_response"
                    });
                }
            } else {
                data = responseText;
            }
        }
    }

    // Step 3: Handle HTTP errors.
    if (!response.ok) {
        throw new ApiError("HTTP request failed", {
            status: response.status,
            type: "http",
            data
        });
    }

    // Step 4: Return successful response.
    return data;
}
