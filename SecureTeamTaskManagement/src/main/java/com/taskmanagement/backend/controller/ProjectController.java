package com.taskmanagement.backend.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanagement.backend.dto.request.CreateProjectRequest;
import com.taskmanagement.backend.dto.request.UpdateProjectRequest;
import com.taskmanagement.backend.dto.response.ProjectResponse;
import com.taskmanagement.backend.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Create a new project
    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
        @RequestParam Long managerId,
        @Valid @RequestBody CreateProjectRequest request ) {

            ProjectResponse response = projectService.createProject(request, managerId);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

    // Get project by ID
    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> getProjectById (
        @PathVariable Long projectId ) {

            ProjectResponse response = projectService.getProjectById(projectId);

            return ResponseEntity.ok(response);
        }

    // Get all projects with pagination and sorting
    @GetMapping
    public ResponseEntity<Page<ProjectResponse>> getAllProjects (
         Pageable pageable) {

            Page<ProjectResponse> response = projectService.getAllProjects(pageable);

            return ResponseEntity.ok(response);
         }

     // Get projects belonging to a manager
     @GetMapping("/manager/{managerId}")
     public ResponseEntity<Page<ProjectResponse>> getProjectsByManagerId (
        @PathVariable Long managerId,
        Pageable pageable ) {

             Page<ProjectResponse> response =
                projectService.getProjectsByManagerId(managerId, pageable);

        return ResponseEntity.ok(response);
        }

    // Update project
    @PatchMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> updateProject(

            @PathVariable Long projectId,
            @RequestParam Long managerId,
            @Valid @RequestBody UpdateProjectRequest request) {

        ProjectResponse response =
                projectService.updateProject(projectId, managerId, request);

        return ResponseEntity.ok(response);
    }

    // Delete project
    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(

            @PathVariable Long projectId,
            @RequestParam Long managerId) {

        projectService.deleteProject(projectId, managerId);

        return ResponseEntity.noContent().build();
    }
}
