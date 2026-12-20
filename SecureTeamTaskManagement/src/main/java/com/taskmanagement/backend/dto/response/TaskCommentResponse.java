
package com.taskmanagement.backend.dto.response;

import java.time.LocalDateTime;

public class TaskCommentResponse {

    private Long id;
    private String comment;
    private LocalDateTime createdAt;

    private Long taskId;

    private Long userId;
    private String username;

    public TaskCommentResponse() {
    }

    public TaskCommentResponse(
            Long id,
            String comment,
            LocalDateTime createdAt,
            Long taskId,
            Long userId,
            String username) {

        this.id = id;
        this.comment = comment;
        this.createdAt = createdAt;
        this.taskId = taskId;
        this.userId = userId;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
