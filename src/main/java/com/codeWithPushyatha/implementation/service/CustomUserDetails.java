package com.codeWithPushyatha.implementation.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.codeWithPushyatha.implementation.repository.UserRepository;
import com.codeWithPushyatha.implementation.model.User; // Your custom User class

@Service
public class CustomUserDetails implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetails(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with given username");
        }

        return  org.springframework.security.core.userdetails.User.withUsername(user.getUsername()) .password(user.getPassword()).authorities("USER").build();
    }
}