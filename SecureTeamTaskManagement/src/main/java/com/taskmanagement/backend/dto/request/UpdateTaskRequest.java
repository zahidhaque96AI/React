
package com.taskmanagement.backend.dto.request;

import jakarta.validation.constraints.Size;

public class UpdateTaskRequest {

    @Size(max = 150,
          message = "Task title cannot exceed 150 characters")
    private String title;

    @Size(max = 2000,
          message = "Task description cannot exceed 2000 characters")
    private String description;

    public UpdateTaskRequest() {
    }

    public UpdateTaskRequest(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
