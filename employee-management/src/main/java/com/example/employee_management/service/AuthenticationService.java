package com.example.employee_management.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.employee_management.dto.LoginResponse;
import com.example.employee_management.entity.User;
import com.example.employee_management.repository.UserRepository;
import com.example.employee_management.security.JwtService;


@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthenticationService(
        UserRepository userRepository,
        PasswordEncoder passwordEncoder,
        JwtService  jwtService ) {

            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
            this.jwtService = jwtService;
    }

    public LoginResponse login(String username, String password) {

        // find the user in the database
        User user = userRepository.findByUsername(username)
                    .orElseThrow( () -> 
                        new BadCredentialsException( "Invalid username or password"));

        // verify password
        if(!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        // generate JWT
        String token = jwtService.generateToken (
            user.getUsername(),
            user.getRole().name()
        );

        return new LoginResponse(token, user.getUsername(), user.getRole().name());
    }

}
