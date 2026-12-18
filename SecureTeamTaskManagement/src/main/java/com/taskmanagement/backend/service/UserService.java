
package com.taskmanagement.backend.service;

import com.taskmanagement.backend.entity.Role;
import com.taskmanagement.backend.entity.User;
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
    public User createUser(User user, String roleName) {

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));

        user.setRoles(new HashSet<>());
        user.getRoles().add(role);

        return userRepository.save(user);
    }

    public User getUserById(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with ID: " + userId));
    }

    public User getUserByUsername(String username) {

        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + username));
    }

    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Transactional
    public User updateUser(Long userId, User updatedUser) {

        User existingUser = getUserById(userId);

        if (userRepository.existsByUsernameAndIdNot(
                updatedUser.getUsername(), userId)) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmailAndIdNot(
                updatedUser.getEmail(), userId)) {
            throw new RuntimeException("Email already exists");
        }

        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());

        return existingUser;
    }

    @Transactional
    public User disableUser(Long userId) {

        User user = getUserById(userId);
        user.setEnabled(false);

        return user;
    }

    @Transactional
    public User enableUser(Long userId) {

        User user = getUserById(userId);
        user.setEnabled(true);

        return user;
    }

    @Transactional
    public User assignRole(Long userId, String roleName) {

        User user = getUserById(userId);

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() ->
                        new RuntimeException("Role not found: " + roleName));

        user.getRoles().add(role);

        return user;
    }

    @Transactional
    public void deleteUser(Long userId) {

        User user = getUserById(userId);
        userRepository.delete(user);
    }
}
