package com.example.employee_management.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import java.util.List;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.DispatcherType;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {

        http
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            /*
                - authorizeHttpRequests() tells Spring Security that we are defining access rules.
                - auth represents the authorization configuration.
                - requestMatchers() identifies which requests a rule applies to.
                - permitAll() allows access without authentication.
                - authenticated() requires a valid authenticated user.
            */
            .authorizeHttpRequests(auth -> auth

                // Allow Spring Boot to process error dispatches
                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                 // Login is public
                .requestMatchers("/api/auth/**").permitAll()
            
                /*
                1. Match only HTTP GET requests.
                2. The URL must match /api/employees or a path beneath it.
                3. The authenticated user must have either ROLE_ADMIN or ROLE_EMPLOYEE.

                Why use /** instead of just /api/employees?
                endpoints can be
                    GET /api/employees
                    GET /api/employees/10
                    GET /api/employees/department/5
                */
                // ADMIN and EMPLOYEE can view employees
                .requestMatchers(HttpMethod.GET, "/api/employees/**")
                    .hasAnyRole("ADMIN", "EMPLOYEE")

                // Only ADMIN can add employees
                .requestMatchers(HttpMethod.POST, "/api/employees/**")
                    .hasRole("ADMIN")

                // Only ADMIN can update employees
                .requestMatchers(HttpMethod.PUT, "/api/employees/**")
                .hasRole("ADMIN")

                // Only ADMIN can delete employees
                .requestMatchers(HttpMethod.DELETE, "/api/employees/**")
                    .hasRole("ADMIN")

                // Everything else requires authentication
                .anyRequest().authenticated()
            )
            // Register our JWT filter here
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }

    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration(
            JwtAuthenticationFilter filter) {

        FilterRegistrationBean<JwtAuthenticationFilter> registration =
                new FilterRegistrationBean<>(filter);

        registration.setEnabled(false);

        return registration;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
            List.of("http://localhost:5173")
        );

        configuration.setAllowedMethods(
            List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
        );

        configuration.setAllowedHeaders(
            List.of("Authorization", "Content-Type", "Accept")
        );

        configuration.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source =
            new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}