package com.taskmanagement.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanagement.backend.entity.Task;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(String status);

    List<Task> findByProjectId(Long projectId);

    List<Task> findByAssignedUserId(Long userId);

    List<Task> findByTitle(String title);

    Page<Task> findByProjectId(Long projectId, Pageable pageable);

    Page<Task> findByAssignedUserId(Long userId, Pageable pageable);
}
