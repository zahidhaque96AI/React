
package com.taskmanagement.backend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AssignUserRequest {

    @NotNull(message = "Assigned user ID is required")
    @Positive(message = "Assigned user ID must be greater than zero")
    private Long assignedUserId;

    public AssignUserRequest() {
    }

    public AssignUserRequest(Long assignedUserId) {
        this.assignedUserId = assignedUserId;
    }

    public Long getAssignedUserId() {
        return assignedUserId;
    }

    public void setAssignedUserId(Long assignedUserId) {
        this.assignedUserId = assignedUserId;
    }
}
