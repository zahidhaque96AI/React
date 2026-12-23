package com.taskmanagement.backend.service;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taskmanagement.backend.dto.request.AssignUserRequest;
import com.taskmanagement.backend.dto.request.CreateTaskRequest;
import com.taskmanagement.backend.dto.request.UpdateTaskRequest;
import com.taskmanagement.backend.dto.request.UpdateTaskStatusRequest;
import com.taskmanagement.backend.dto.response.TaskResponse;
import com.taskmanagement.backend.entity.Project;
import com.taskmanagement.backend.entity.Task;
import com.taskmanagement.backend.entity.User;
import com.taskmanagement.backend.enums.TaskStatus;
import com.taskmanagement.backend.exception.InvalidRequestException;
import com.taskmanagement.backend.exception.ResourceNotFoundException;
import com.taskmanagement.backend.mapper.TaskMapper;
import com.taskmanagement.backend.repository.ProjectRepository;
import com.taskmanagement.backend.repository.TaskRepository;
import com.taskmanagement.backend.repository.UserRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskService(
            TaskRepository taskRepository, 
            ProjectRepository projectRepository,
            UserRepository userRepository) {

        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    // 1. Create a new task
    @Transactional
    public TaskResponse createTask(CreateTaskRequest request) {

        Project project = projectRepository.findById(request.getProjectId())
            .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with ID: " + request.getProjectId()));
        
        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setProject(project);
        task.setStatus(TaskStatus.TODO);

        Task savedTask = taskRepository.save(task);

        return TaskMapper.toResponse(savedTask);
    }

    // 2. Get a task by ID
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long taskId) {

        Task task = taskRepository.findById(taskId)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Task not found with ID: " + taskId));
        
        return TaskMapper.toResponse(task);
    }
    
    // 3. Get all tasks with pagination
    @Transactional(readOnly = true)
    public Page<TaskResponse> getAllTasks(Pageable pageable) {

        Page<Task> tasks = taskRepository.findAll(pageable);

        return tasks.map(TaskMapper::toResponse);
    }

    // 4. Get tasks belonging to a project
    @Transactional(readOnly = true)
    public Page<TaskResponse> getTasksByProjectId(
        Long projectId,
        Pageable pageable) {

            if(!projectRepository.existsById(projectId)) {

                throw new ResourceNotFoundException(
                    "Project not found with ID: " + projectId);
            }

        Page<Task> tasks = taskRepository.findByProjectId(projectId, pageable);

        return tasks.map(TaskMapper::toResponse);
                
    }

    // 5. Get tasks assigned to a user
    @Transactional(readOnly = true)
    public Page<TaskResponse> getTasksByAssignedUserId(
        Long userId,
        Pageable pageable ) {

            if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException(
                    "User not found with ID: " + userId);
            }

            Page<Task> tasks = taskRepository.findByAssignedUserId(userId, pageable);

            return tasks.map(TaskMapper::toResponse);
        }
    
        // 6. Update task title and description
        @Transactional(readOnly = false)
        public TaskResponse updateTask(
            Long taskId,
            UpdateTaskRequest request
        ) {

            Task task = findTaskEntityById(taskId);

            if (request.getTitle() != null) {
                task.setTitle(request.getTitle());
            }
            
            if(request.getDescription() != null) {
                task.setDescription(request.getDescription());
            }
            
            return TaskMapper.toResponse(task);
        }

    // 7. Assign a task to a user
    @Transactional
    public TaskResponse assignUser(
        Long taskId,
        AssignUserRequest request ) {

            Task task = findTaskEntityById(taskId);

            User user = userRepository.findById(request.getAssignedUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: "
                                        + request.getAssignedUserId()));
            task.setAssignedUser(user);
            return TaskMapper.toResponse(task);
        }

    // 8. Update task status
    @Transactional
    public TaskResponse updateTaskStatus(
            Long taskId,
            UpdateTaskStatusRequest request) {

        Task task = findTaskEntityById(taskId);

        TaskStatus status = request.getStatus();

        if (status == null) {
            throw new InvalidRequestException(
                    "Invalid task status: " + status);
        }

        task.setStatus(status);

        return TaskMapper.toResponse(task);
    }

    // 9. Delete a task
    @Transactional
    public void deleteTask(Long taskId) {

        Task task = findTaskEntityById(taskId);

        taskRepository.delete(task);
    }

    // Private helper: retrieve the managed Task entity
    private Task findTaskEntityById(Long taskId) {

        return taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with ID: " + taskId));
    }
}
