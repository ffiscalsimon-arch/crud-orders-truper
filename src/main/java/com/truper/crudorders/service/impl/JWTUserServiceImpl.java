package com.truper.crudorders.service.impl;

import com.truper.crudorders.entity.UserEntity;
import com.truper.crudorders.exception.ResourceNotFoundException;
import com.truper.crudorders.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

/**
 * Service to User information
 */
@Service
public class JWTUserServiceImpl implements UserDetailsService{

    private final UserRepository userRepository;

    public JWTUserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Get user information
     *
     * @param username the username identifying the user whose data is required.
     * @return User information
     */
    @Override
    public UserDetails loadUserByUsername(@NonNull String username) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }


}
