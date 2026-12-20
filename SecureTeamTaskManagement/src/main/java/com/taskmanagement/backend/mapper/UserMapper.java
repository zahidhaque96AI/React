package com.taskmanagement.backend.mapper;

import com.taskmanagement.backend.dto.response.UserResponse;
import com.taskmanagement.backend.entity.Role;
import com.taskmanagement.backend.entity.User;

import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserResponse toResponse(User user) {
        Set<String> roleNames = user.getRoles()
            .stream()
            .map(Role::getName)
            .collect(Collectors.toSet());

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setEnabled(user.isEnabled());
        response.setRoles(roleNames);

        return response;
    }
}
