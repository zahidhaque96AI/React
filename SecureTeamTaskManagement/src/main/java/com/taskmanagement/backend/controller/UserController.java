package com.taskmanagement.backend.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanagement.backend.dto.request.AssignRoleRequest;
import com.taskmanagement.backend.dto.request.CreateUserRequest;
import com.taskmanagement.backend.dto.request.UpdateUserRequest;
import com.taskmanagement.backend.dto.response.UserResponse;
import com.taskmanagement.backend.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 1. Create a user
    @PostMapping
    public ResponseEntity<UserResponse> createUser(
        @Valid @RequestBody CreateUserRequest request ) {

            UserResponse response = userService.createUser(request);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

    // 2. Get user by ID
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long userId) {

        UserResponse response = userService.getUserById(userId);
        return ResponseEntity.ok(response);
    }

    // 3. Get user by username
    @GetMapping("/username/{username}")
    public ResponseEntity<UserResponse> getUserByUsername(
        @PathVariable String username) {

        UserResponse response = userService.getUserByUsername(username);
        return ResponseEntity.ok(response);
    }

     // 4. Get all users with pagination
     @GetMapping
     public ResponseEntity<Page<UserResponse>> getAllUsers(Pageable pageable) {

        Page<UserResponse> response = userService.getAllUsers(pageable);

        return ResponseEntity.ok(response);
     }

     // 5. Update user
     @PutMapping("/{userId}")
     public ResponseEntity<UserResponse> UpdateUser(
        @PathVariable Long userId,
        @Valid @RequestBody UpdateUserRequest request ) {

            UserResponse response = userService.updateUser(userId, request);

            return ResponseEntity.ok(response);
        }

    // 6. Disable user
    @PatchMapping("/{userId}/disable")
    public ResponseEntity<UserResponse> disableUser(
        @PathVariable Long userId ) {

            UserResponse response = userService.disableUser(userId);

            return ResponseEntity.ok(response);
        }

    // 7. Enable user
    @PatchMapping("/{userId}/enable")
    public ResponseEntity<UserResponse> enableUser (
        @PathVariable Long userId
    ) {
        UserResponse response = userService.enableUser(userId);
        return ResponseEntity.ok(response);
    }

    // 8. Assign role to user
    @PatchMapping("/{userId}/roles")
    public ResponseEntity<UserResponse> assignRole (
        @PathVariable Long userId,
        @Valid @RequestBody AssignRoleRequest request ) {

            UserResponse response = userService.assignRole(userId, request);

            return ResponseEntity.ok(response);
        }
    // 9. Delete user
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser( 
    @PathVariable Long userId) {

        userService.deleteUser(userId);

        return ResponseEntity.noContent().build();
    }

}
