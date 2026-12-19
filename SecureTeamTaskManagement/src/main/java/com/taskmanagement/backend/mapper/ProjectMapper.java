package com.taskmanagement.backend.mapper;

import com.taskmanagement.backend.dto.response.ProjectResponse;
import com.taskmanagement.backend.entity.Project;

public class ProjectMapper {

    public static ProjectResponse toResponse(Project project) {

        ProjectResponse response = new ProjectResponse();

        response.setId(project.getId());
        response.setName(project.getName());
        response.setDescription(project.getDescription());

        response.setManagerId(project.getManager().getId());
        response.setManagerUsername(
                project.getManager().getUsername());

        return response;
    }
}