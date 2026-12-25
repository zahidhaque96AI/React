package com.taskmanagement.backend.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.taskmanagement.backend.entity.User;
import com.taskmanagement.backend.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        

        User user = userRepository.findByUsername(username)
            .orElseThrow( () -> 
                new UsernameNotFoundException("User not found: "   +username));

        
        return org.springframework.security.core.userdetails.User
            .withUsername(user.getUsername())
            .password(user.getPassword())
            .authorities(
                user.getRoles().stream()
                    .map(role -> role.getName())
                    .toArray(String[]::new)
            )
            .disabled(!user.isEnabled())
            .build();
            
    }

}
