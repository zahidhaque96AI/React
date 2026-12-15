
export class ApiError extends Error {
    constructor(message, {
        status = null,
        type = "unknown",
        data = null
    } = {}) {
        super(message);

        this.name = "ApiError";
        this.status = status;
        this.type = type;
        this.data = data;
    }
}

export function handleApiError(error) {

    if (error instanceof ApiError) {

        // Network failures
        if (error.type === "network") {
            return {
                type: "network",
                status: null,
                message: "Unable to connect to the server. Please try again.",
                data: null
            };
        }

        // Request cancelled
        if (error.type === "abort") {
            return {
                type: "abort",
                status: null,
                message: "The request was cancelled.",
                data: null
            };
        }

        // Prefer a useful message from Spring Boot.
        const backendMessage =
            error.data?.message ||
            error.data?.detail ||
            error.data?.error;

        if (backendMessage) {
            return {
                type: error.type,
                status: error.status,
                message: backendMessage,
                data: error.data
            };
        }

        // Fallback messages for HTTP errors.
        const messages = {
            400: "Invalid request. Please check your input.",
            401: "Authentication required. Please log in.",
            403: "You don't have permission to perform this action.",
            404: "The requested resource was not found.",
            409: "A conflict occurred.",
            500: "An internal server error occurred.",
            503: "The server is temporarily unavailable."
        };

        return {
            type: error.type,
            status: error.status,
            message:
                messages[error.status] ||
                error.message ||
                "An unexpected error occurred.",
            data: error.data
        };
    }

    if (error instanceof TypeError) {
        return {
            type: "network",
            status: null,
            message: "Unable to connect to the server. Please try again.",
            data: null
        };
    }

    return {
        type: "unknown",
        status: null,
        message: "An unexpected error occurred.",
        data: null
    };
}
