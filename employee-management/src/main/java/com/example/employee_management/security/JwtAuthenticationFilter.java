package com.example.employee_management.security;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    /*
        An HTTP request contains different parts:

        GET /api/employees HTTP/1.1
        Host: localhost:8080
        Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
        Accept: application/json
    */

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, 
            HttpServletResponse response, 
            FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Read Authorization header
        String authHeader = request.getHeader("Authorization");

        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. Extract JWT
        String token = authHeader.substring(7);
       // System.out.println("Authorization header received");


        // 3. Validate JWT
        if(!jwtService.isTokenValid(token)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 4. Extract username and role
        String username = jwtService.extractUsername(token);
        String role = jwtService.extractRole(token);

        System.out.println("Authenticated username: " + username);
        System.out.println("Role from JWT: " + role);

        // 5. Establish authentication
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));

        UsernamePasswordAuthenticationToken authentication =
            new UsernamePasswordAuthenticationToken(username, null, authorities);
        
        // Attach request details
        authentication.setDetails(
            new WebAuthenticationDetailsSource().buildDetails(request)
        );

        // Store authentication in SecurityContextHolder
        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        // trace
        System.out.println("JWT AUTHENTICATION SUCCESSFUL");
        System.out.println(
            "Authenticated user: " +
                SecurityContextHolder.getContext()
                    .getAuthentication().getName()
        );
        System.out.println("Username: " + authentication.getName());

        System.out.println("Authorities: " + authentication.getAuthorities());

        System.out.println("Authenticated: " + authentication.isAuthenticated());
        // trace end

        // 6. Continue filter chain
        //System.out.println("JWT Filter executed");
        filterChain.doFilter(request, response);
    }

}
