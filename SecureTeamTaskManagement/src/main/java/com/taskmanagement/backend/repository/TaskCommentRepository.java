package com.taskmanagement.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanagement.backend.entity.TaskComment;
import java.util.List;

public interface TaskCommentRepository extends JpaRepository<TaskComment, Long> {

    List<TaskComment> findByTaskId(Long taskId);

    List<TaskComment> findByUserId(Long userId);
}
