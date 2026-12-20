
package com.taskmanagement.backend.dto.request;

public class CreateTaskCommentRequest {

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
