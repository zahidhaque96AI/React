package com.taskmanagement.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taskmanagement.backend.entity.Project;
import com.taskmanagement.backend.entity.User;
import com.taskmanagement.backend.repository.ProjectRepository;
import com.taskmanagement.backend.repository.UserRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(
            ProjectRepository projectRepository,    
            UserRepository userRepository) {
        
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public User getManagerById(Long managerId) {

        return userRepository.findById(managerId)
            .orElseThrow( () -> 
                new RuntimeException("Manager not found"));
    }
    
    /*
    1	Create a project
    */
   @Transactional
    public Project createProject(
        String name,
        String description,
        Long managerId ) {

        // 1. Find manager
        User manager = getManagerById(managerId);

        // 2. Create a new Project object
        Project project = new Project();

        // project setting
        project.setName(name);
        project.setDescription(description);

        project.setManager(manager);
        return projectRepository.save(project);
    }

    // 2 Retrieve a project by ID
    @Transactional(readOnly = true)
    public Project getProjectById(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Project not found with ID: " + projectId
                        ));
    }
   
   // 3	Retrieve all projects with pagination
   @Transactional(readOnly = true)
   public Page<Project> getAllProjects(Pageable pageable) {
        return projectRepository.findAll(pageable);
   }

   // 4	Retrieve projects belonging to a manager
   @Transactional(readOnly = true)
   public Page<Project> getProjectsByManagerId(Long managerId, Pageable pageable) {

        userRepository.findById(managerId)
            .orElseThrow( () -> new RuntimeException("Manager not found"));

        return projectRepository.findByManagerId(managerId, pageable);
   }
   
   // 5	Update a project
   @Transactional
   public Project updateProject(
        Long projectId,
        Long managerId,
        String name,
        String description ) {

            // retrieve the existing project
            Project existingProject = getProjectForManager(projectId, managerId);

            // update the project
            existingProject.setName(name);
            existingProject.setDescription(description);

            // retun the updated project
            return existingProject;
        }

    // 6	Delete a project
    @Transactional
    public void deleteProject(Long projectId) {
        // check for valid project id
        Project project = projectRepository.findById(projectId)
            .orElseThrow( () -> new RuntimeException("Project not found for ID: " + projectId));

        projectRepository.delete(project);
    }
   /*
    7	Enforce manager ownership rules
    */
   private Project getProjectForManager(
        Long projectId, Long managerId) {

            Project project = getProjectById(projectId);

            if(!project.getManager().getId().equals(managerId)) {
                throw new RuntimeException(
                "You are not authorized to access this project"); 
            }

            return project;
        }

}
