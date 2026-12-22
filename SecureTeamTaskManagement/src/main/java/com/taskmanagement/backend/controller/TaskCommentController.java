
package com.taskmanagement.backend.controller;

import com.taskmanagement.backend.dto.request.CreateTaskCommentRequest;
import com.taskmanagement.backend.dto.response.TaskCommentResponse;
import com.taskmanagement.backend.service.TaskCommentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskCommentController {

    private final TaskCommentService taskCommentService;

    public TaskCommentController(TaskCommentService taskCommentService) {
        this.taskCommentService = taskCommentService;
    }

    // 1. Create a comment for a task
    @PostMapping("/api/tasks/{taskId}/comments")
    public ResponseEntity<TaskCommentResponse> createComment(
            @PathVariable Long taskId,
            @RequestParam Long userId,
            @RequestBody CreateTaskCommentRequest request) {

        TaskCommentResponse response =
                taskCommentService.createComment(taskId, userId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 2. Get comment by ID
    @GetMapping("/api/comments/{commentId}")
    public ResponseEntity<TaskCommentResponse> getCommentById(
            @PathVariable Long commentId) {

        TaskCommentResponse response =
                taskCommentService.getCommentById(commentId);

        return ResponseEntity.ok(response);
    }

    // 3. Get all comments for a task
    @GetMapping("/api/tasks/{taskId}/comments")
    public ResponseEntity<List<TaskCommentResponse>> getCommentsByTaskId(
            @PathVariable Long taskId) {

        List<TaskCommentResponse> response =
                taskCommentService.getCommentsByTaskId(taskId);

        return ResponseEntity.ok(response);
    }

    // 4. Get all comments created by a user
    @GetMapping("/api/users/{userId}/comments")
    public ResponseEntity<List<TaskCommentResponse>> getCommentsByUserId(
            @PathVariable Long userId) {

        List<TaskCommentResponse> response =
                taskCommentService.getCommentsByUserId(userId);

        return ResponseEntity.ok(response);
    }

    // 5. Delete a comment
    @DeleteMapping("/api/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long commentId) {

        taskCommentService.deleteComment(commentId);

        return ResponseEntity.noContent().build();
    }
}
