package com.taskmanagement.backend.service;

import java.util.HashSet;

import org.springframework.stereotype.Service;

import com.taskmanagement.backend.entity.Role;
import com.taskmanagement.backend.entity.User;
import com.taskmanagement.backend.repository.RoleRepository;
import com.taskmanagement.backend.repository.UserRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public User createUser(User user, String roleName) {

        if(userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException(user.getUsername() + " username already exists");
        }

        if(userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException(user.getEmail() + " email already exists");
        }

        Role role = roleRepository.findByName(roleName)
                .orElseThrow( () -> new RuntimeException("Role " + roleName + " not found"));

        user.setRoles(new HashSet<>());
        user.getRoles().add(role);

        return userRepository.save(user);
    }

    public User getUserById(Long userId) {

        return userRepository.findById(userId)
            .orElseThrow( () ->
                    new RuntimeException("User not found by ID: " + userId));
    }
}
