package com.taskmanagement.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreateTaskRequest {

    @NotBlank(message = "Task title is required")
    @Size(min = 3, max = 150,
          message = "Task title must be between 3 and 150 characters")
    private String title;

    @NotBlank(message = "Task description is required")
    @Size(max = 2000,
          message = "Task description cannot exceed 2000 characters")
    private String description;

    @NotNull(message = "Project ID is required")
    @Positive(message = "Project ID must be greater than zero")
    private Long projectId;
    
    public CreateTaskRequest() {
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

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    
}
