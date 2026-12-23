package com.taskmanagement.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AssignRoleRequest {

    @NotBlank(message = "Role name is required")
    @Size(max = 50,
          message = "Role name cannot exceed 50 characters")
    private String roleName;

    public AssignRoleRequest() {

    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    
}
