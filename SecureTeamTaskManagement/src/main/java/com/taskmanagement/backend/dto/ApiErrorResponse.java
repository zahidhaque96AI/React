
package com.taskmanagement.backend.dto;

import java.time.LocalDateTime;

/*
    {
    "timestamp": "2026-12-23T10:30:00",
    "status": 404,
    "error": "Not Found",
    "message": "Project not found with ID: 100",
    "path": "/api/projects/100"
    }
*/

public class ApiErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    public ApiErrorResponse(
            LocalDateTime timestamp,
            int status,
            String error,
            String message,
            String path) {

        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }
}
