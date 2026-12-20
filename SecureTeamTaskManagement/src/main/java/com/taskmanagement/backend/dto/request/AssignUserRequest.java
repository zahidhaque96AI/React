
package com.taskmanagement.backend.dto.request;

public class AssignUserRequest {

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
