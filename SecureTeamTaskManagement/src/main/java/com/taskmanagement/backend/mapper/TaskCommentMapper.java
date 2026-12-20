
package com.taskmanagement.backend.mapper;

import com.taskmanagement.backend.dto.response.TaskCommentResponse;
import com.taskmanagement.backend.entity.TaskComment;

public class TaskCommentMapper {

    public static TaskCommentResponse toResponse(TaskComment taskComment) {

        TaskCommentResponse response = new TaskCommentResponse();

        response.setId(taskComment.getId());
        response.setComment(taskComment.getComment());
        response.setCreatedAt(taskComment.getCreatedAt());

        response.setTaskId(taskComment.getTask().getId());

        response.setUserId(taskComment.getUser().getId());
        response.setUsername(taskComment.getUser().getUsername());

        return response;
    }
}
