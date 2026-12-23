package com.taskmanagement.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taskmanagement.backend.dto.request.CreateProjectRequest;
import com.taskmanagement.backend.dto.request.UpdateProjectRequest;
import com.taskmanagement.backend.dto.response.ProjectResponse;
import com.taskmanagement.backend.entity.Project;
import com.taskmanagement.backend.entity.User;
import com.taskmanagement.backend.exception.AccessDeniedException;
import com.taskmanagement.backend.exception.DuplicateResourceException;
import com.taskmanagement.backend.exception.InvalidRequestException;
import com.taskmanagement.backend.exception.ResourceNotFoundException;
import com.taskmanagement.backend.mapper.ProjectMapper;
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
                new ResourceNotFoundException("Manager not found"));
    }
    
    /*
    1	Create a project
    */
   @Transactional
    public ProjectResponse createProject(
        CreateProjectRequest request,
        Long managerId ) {

        // 1. Find manager
        User manager = getManagerById(managerId);

        if(projectRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException(
                "Project already exists with name: " + request.getName());
        }

        // 2. Create a new Project object
        Project project = new Project();

        // project setting
        project.setName(request.getName());
        project.setDescription(request.getDescription());

        project.setManager(manager);
        Project savedProject = projectRepository.save(project);
        return ProjectMapper.toResponse(savedProject);
    }

    // 2 Retrieve a project by ID
    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long projectId) {
        
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with ID: " + projectId
                        ));
        return ProjectMapper.toResponse(project);
    }
   
   // 3	Retrieve all projects with pagination
   @Transactional(readOnly = true)
   public Page<ProjectResponse> getAllProjects(Pageable pageable) {
        Page<Project> projects = projectRepository.findAll(pageable);

        return projects.map(ProjectMapper::toResponse);
   }

   // 4	Retrieve projects belonging to a manager
   @Transactional(readOnly = true)
   public Page<ProjectResponse> getProjectsByManagerId(Long managerId, Pageable pageable) {

        userRepository.findById(managerId)
            .orElseThrow( () -> new ResourceNotFoundException("Manager not found with Id: " + managerId));

        Page<Project> projects = projectRepository.findByManagerId(managerId, pageable);

        return projects.map(ProjectMapper::toResponse);
   }
   
   // 5	Update a project
   @Transactional
   public ProjectResponse updateProject(
        Long projectId,
        Long managerId,
        UpdateProjectRequest request ) {

            // retrieve the existing project
            Project existingProject = getProjectForManager(projectId, managerId);

            if (request.getName() == null
                && request.getDescription() == null) {

            throw new InvalidRequestException(
                    "At least one project field must be provided");
            }

            if(request.getName() != null) {
                existingProject.setName(request.getName());
            }

            if(request.getDescription() != null ) {
                existingProject.setDescription(request.getDescription());
            }

            // retun the updated project
            return ProjectMapper.toResponse(existingProject);
        }

    // 6	Delete a project
    @Transactional
    public void deleteProject(Long projectId, Long managerId) {
        // check for valid project id
        Project project = projectRepository.findById(projectId)
            .orElseThrow( () -> new ResourceNotFoundException("Project not found for ID: " + projectId));

        projectRepository.delete(project);
    }
   /*
    7	Enforce manager ownership rules
    */
   private Project getProjectForManager(
        Long projectId, Long managerId) {

            Project project = findProjectEntityById(projectId);

            if(!project.getManager().getId().equals(managerId)) {
                throw new AccessDeniedException(
                "You are not authorized to access this project"); 
            }

            return project;
        }

    private Project findProjectEntityById(Long projectId) {

    return projectRepository.findById(projectId)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Project not found with ID: " + projectId));
    }
}
