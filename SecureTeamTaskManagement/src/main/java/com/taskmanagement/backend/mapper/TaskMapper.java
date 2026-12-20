
package com.taskmanagement.backend.mapper;

import com.taskmanagement.backend.dto.response.TaskResponse;
import com.taskmanagement.backend.entity.Task;

public class TaskMapper {

    public static TaskResponse toResponse(Task task) {

        TaskResponse response = new TaskResponse();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus().name());

        response.setProjectId(task.getProject().getId());
        response.setProjectName(task.getProject().getName());

        if (task.getAssignedUser() != null) {

            response.setAssignedUserId(
                    task.getAssignedUser().getId());

            response.setAssignedUsername(
                    task.getAssignedUser().getUsername());
        }

        return response;
    }
}
