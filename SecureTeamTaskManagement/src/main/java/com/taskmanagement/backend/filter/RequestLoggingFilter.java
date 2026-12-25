package com.taskmanagement.backend.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter{


    public RequestLoggingFilter() {
        System.out.println("RequestLoggingFilter bean created!");
    }
    
    @Override
    protected void doFilterInternal(
        HttpServletRequest request, 
        HttpServletResponse response, 
        FilterChain filterChain)
            throws ServletException, IOException {
      
        System.out.println("========== REQUEST START ==========");

        System.out.println("HTTP Method: " + request.getMethod());
        System.out.println("Request URI: " + request.getRequestURI());

        long startTime = System.currentTimeMillis();

        // continue processing the request
         try {
            filterChain.doFilter(request, response);
        } finally {
            long executionTime =
                    System.currentTimeMillis() - startTime;
            System.out.println("HTTP Status: " + response.getStatus());
            System.out.println("Execution Time: " + executionTime + " ms");

            System.out.println("========== REQUEST END ==========");
        }
    }

}
