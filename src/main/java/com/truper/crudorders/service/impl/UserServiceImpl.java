package com.truper.crudorders.service.impl;

import com.truper.crudorders.dto.UserDTO;
import com.truper.crudorders.entity.UserEntity;
import com.truper.crudorders.exception.UserExistException;
import com.truper.crudorders.repository.UserRepository;
import com.truper.crudorders.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Register a user
     * @param user data
     * @return data registered
     */
    @Override
    public UserDTO register(UserDTO user) throws UserExistException {
        String username = user.getUsername();
        Optional<UserEntity> optionalUserEntity = userRepository.findByUsername(username);
        if (optionalUserEntity.isPresent()) {
            throw new UserExistException("User with username " + username + " already exists");
        }
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(username);
        userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        userEntity.setRole(user.getRole());
        userRepository.save(userEntity);
        return user;
    }
}
