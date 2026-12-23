
package com.taskmanagement.backend.service;

import com.taskmanagement.backend.dto.request.CreateTaskCommentRequest;
import com.taskmanagement.backend.dto.response.TaskCommentResponse;
import com.taskmanagement.backend.entity.Task;
import com.taskmanagement.backend.entity.TaskComment;
import com.taskmanagement.backend.entity.User;
import com.taskmanagement.backend.exception.ResourceNotFoundException;
import com.taskmanagement.backend.mapper.TaskCommentMapper;
import com.taskmanagement.backend.repository.TaskCommentRepository;
import com.taskmanagement.backend.repository.TaskRepository;
import com.taskmanagement.backend.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskCommentService {

    private final TaskCommentRepository taskCommentRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskCommentService(
            TaskCommentRepository taskCommentRepository,
            TaskRepository taskRepository,
            UserRepository userRepository) {

        this.taskCommentRepository = taskCommentRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // 1. Create a comment for a task
    @Transactional
    public TaskCommentResponse createComment(
            Long taskId,
            Long userId,
            CreateTaskCommentRequest request) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with ID: " + taskId));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        TaskComment taskComment = new TaskComment();

        taskComment.setComment(request.getComment());
        taskComment.setTask(task);
        taskComment.setUser(user);
        taskComment.setCreatedAt(LocalDateTime.now());

        TaskComment savedComment =
                taskCommentRepository.save(taskComment);

        return TaskCommentMapper.toResponse(savedComment);
    }

    // 2. Get a comment by ID
    @Transactional(readOnly = true)
    public TaskCommentResponse getCommentById(Long commentId) {

        TaskComment taskComment = findCommentEntityById(commentId);

        return TaskCommentMapper.toResponse(taskComment);
    }

    // 3. Get all comments belonging to a task
    @Transactional(readOnly = true)
    public List<TaskCommentResponse> getCommentsByTaskId(Long taskId) {

        if (!taskRepository.existsById(taskId)) {
            throw new ResourceNotFoundException(
                    "Task not found with ID: " + taskId);
        }

        List<TaskComment> comments =
                taskCommentRepository.findByTaskId(taskId);

        return comments.stream()
                .map(TaskCommentMapper::toResponse)
                .toList();
    }

    // 4. Get all comments written by a user
    @Transactional(readOnly = true)
    public List<TaskCommentResponse> getCommentsByUserId(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException(
                    "User not found with ID: " + userId);
        }

        List<TaskComment> comments =
                taskCommentRepository.findByUserId(userId);

        return comments.stream()
                .map(TaskCommentMapper::toResponse)
                .toList();
    }

    // 5. Delete a comment
    @Transactional
    public void deleteComment(Long commentId) {

        TaskComment taskComment =
                findCommentEntityById(commentId);

        taskCommentRepository.delete(taskComment);
    }

    // Private helper: retrieve a TaskComment entity
    private TaskComment findCommentEntityById(Long commentId) {

        return taskCommentRepository.findById(commentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Comment not found with ID: " + commentId));
    }
}
