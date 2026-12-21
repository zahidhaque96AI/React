
package com.taskmanagement.backend.service;

import com.taskmanagement.backend.dto.request.AssignRoleRequest;
import com.taskmanagement.backend.dto.request.CreateUserRequest;
import com.taskmanagement.backend.dto.request.UpdateUserRequest;
import com.taskmanagement.backend.dto.response.UserResponse;
import com.taskmanagement.backend.entity.Role;
import com.taskmanagement.backend.entity.User;
import com.taskmanagement.backend.mapper.UserMapper;
import com.taskmanagement.backend.repository.RoleRepository;
import com.taskmanagement.backend.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(
            UserRepository userRepository,
            RoleRepository roleRepository) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {

        // 1. Check username uniqueness
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // 2. Check email uniqueness
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // 3. Retrieve role
        Role role = roleRepository.findByName(request.getRoleName())
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));

        // 4. Create User entity
        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        // 5. Assign role
        user.setRoles(new HashSet<>());
        user.getRoles().add(role);

        // 6. Save user
        User savedUser = userRepository.save(user);

        // 7. Convert entity to response DTO
        return UserMapper.toResponse(savedUser);
    }

    public UserResponse getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with ID: " + userId));
        
        return UserMapper.toResponse(user);
    }

    @Transactional(readOnly = true)
    public UserResponse  getUserByUsername(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + username));

        return UserMapper.toResponse(user);
    }

    public Page<UserResponse> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);

        return users.map(UserMapper::toResponse);
    }

    @Transactional
    public UserResponse updateUser(Long userId, UpdateUserRequest  request) {

        User existingUser = findUserEntityById(userId);

        if (userRepository.existsByUsernameAndIdNot(
                request.getUsername(), userId)) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmailAndIdNot(
                request.getEmail(), userId)) {
            throw new RuntimeException("Email already exists");
        }

        existingUser.setUsername(request.getUsername());
        existingUser.setEmail(request.getEmail());

        return UserMapper.toResponse(existingUser);
    }

    @Transactional
    public UserResponse disableUser(Long userId) {

        User user = findUserEntityById(userId);
        user.setEnabled(false);

        return UserMapper.toResponse(user);
    }

    @Transactional
    public UserResponse enableUser(Long userId) {

        User user = findUserEntityById(userId);
        user.setEnabled(true);

        return UserMapper.toResponse(user);
    }

    @Transactional
    public UserResponse assignRole(Long userId, AssignRoleRequest request) {

        User user = findUserEntityById(userId);

        Role role = roleRepository.findByName(request.getRoleName())
                .orElseThrow(() ->
                        new RuntimeException("Role not found: " + request.getRoleName()));

        user.getRoles().add(role);

        return UserMapper.toResponse(user);
    }

    @Transactional
    public void deleteUser(Long userId) {

        User user = findUserEntityById(userId);
        userRepository.delete(user);
    }

    private User findUserEntityById(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow( () -> new RuntimeException(
                 "User not found with ID: " + userId));
    }
}
