package com.taskmanagement.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanagement.backend.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    // Retrieve all projects managed by a particular manager
    List<Project> findByManagerId(Long managerId);

    Page<Project> findByManagerId(Long managerId, Pageable pageable);

    // Find a project using its name
    Optional<Project> findByName(String name);

    // Check whether a project with this name exists
    boolean existsByName(String name);
}
