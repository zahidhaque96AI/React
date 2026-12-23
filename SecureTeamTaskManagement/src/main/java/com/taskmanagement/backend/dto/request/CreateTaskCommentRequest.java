
package com.taskmanagement.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateTaskCommentRequest {

    @NotBlank(message = "Comment is required")
    @Size(max = 2000,
          message = "Comment cannot exceed 2000 characters")
    private String comment;

    public CreateTaskCommentRequest() {
    }

    public CreateTaskCommentRequest(String comment) {
        this.comment = comment;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
