package com.example.employee_management.config;

import com.example.employee_management.entity.Role;
import com.example.employee_management.entity.User;
import com.example.employee_management.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            // Create ADMIN user
            if (userRepository.findByUsername("admin").isEmpty()) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
                System.out.println("ADMIN user created");
            }

            // Create EMPLOYEE user
            if (userRepository.findByUsername("john").isEmpty()) {

                User employee = new User();
                employee.setUsername("john");
                employee.setPassword(passwordEncoder.encode("john123"));
                employee.setRole(Role.EMPLOYEE);

                userRepository.save(employee);
                System.out.println("EMPLOYEE user created");
            }
        };
    }
}