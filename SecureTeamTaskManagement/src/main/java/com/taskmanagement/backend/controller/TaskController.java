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
import org.springframework.web.bind.annotation.RestController;

import com.taskmanagement.backend.dto.request.AssignUserRequest;
import com.taskmanagement.backend.dto.request.CreateTaskRequest;
import com.taskmanagement.backend.dto.request.UpdateTaskRequest;
import com.taskmanagement.backend.dto.request.UpdateTaskStatusRequest;
import com.taskmanagement.backend.dto.response.TaskResponse;
import com.taskmanagement.backend.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // 1. Create a new task
    @PostMapping
    public ResponseEntity<TaskResponse> createTask (

        @Valid @RequestBody CreateTaskRequest request ) {

            TaskResponse response = taskService.createTask(request);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

     // 2. Get task by ID
     @GetMapping("/{taskId}")
     public ResponseEntity<TaskResponse> getTaskById (
        @PathVariable Long taskId ) {
            TaskResponse response = taskService.getTaskById(taskId);

            return ResponseEntity.ok(response);         
        }

    // 3. Get all tasks with pagination and sorting
    @GetMapping
    public ResponseEntity<Page<TaskResponse>> getAllTasks (Pageable pageable) {

        Page<TaskResponse> response = taskService.getAllTasks(pageable);
        return ResponseEntity.ok(response);
    }

    // 4. Get tasks belonging to a project
    @GetMapping("/project/{projectId}")
    public ResponseEntity<Page<TaskResponse>> getTasksByProjectId(
        @PathVariable Long projectId,
        Pageable pageable ){

            Page<TaskResponse> response = taskService.getTasksByProjectId(projectId, pageable);
            return ResponseEntity.ok(response);
        }

    // 5. Get tasks assigned to a user
    @GetMapping("/assigned-user/{userId}")
     public ResponseEntity<Page<TaskResponse>> getTasksByAssignedUserId(
            @PathVariable Long userId,
            Pageable pageable) {

                Page<TaskResponse> response =
                    taskService.getTasksByAssignedUserId(userId, pageable);
                
                return ResponseEntity.ok(response);
            }

    // 6. Partially update task details
    @PatchMapping("/{taskId}")
    public ResponseEntity<TaskResponse> updateTask (
        @PathVariable Long taskId,
        @Valid @RequestBody UpdateTaskRequest request 
    ){
        TaskResponse response = taskService.updateTask(taskId, request);
        return ResponseEntity.ok(response);
    }

    // 7. Assign a user to a task
    @PatchMapping("/{taskId}/assign")
    public ResponseEntity<TaskResponse> assignUser(
        @PathVariable Long taskId,
        @Valid @RequestBody AssignUserRequest request
    ){
        TaskResponse response = taskService.assignUser(taskId, request);
        return ResponseEntity.ok(response);
    }

    // 8. Update task status
     @PatchMapping("/{taskId}/status")
     public ResponseEntity<TaskResponse> updateTaskStatus(
            @PathVariable Long taskId,
            @Valid @RequestBody UpdateTaskStatusRequest request) {

        TaskResponse response =
                taskService.updateTaskStatus(taskId, request);

        return ResponseEntity.ok(response);
    }

    // 9. Delete task
     @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long taskId
    ) {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();    
    }
}
