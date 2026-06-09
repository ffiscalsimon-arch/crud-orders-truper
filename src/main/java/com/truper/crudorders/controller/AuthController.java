package com.truper.crudorders.controller;

import com.truper.crudorders.annotation.ExecutionTime;
import com.truper.crudorders.dto.UserDTO;
import com.truper.crudorders.exception.UserExistException;
import com.truper.crudorders.security.JWTUtil;
import com.truper.crudorders.service.impl.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Controller to auth
 */
@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication controller",
        description = "Services for user registration and authentication")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JWTUtil jwtUtil;
    private final UserServiceImpl userService;

    public AuthController(AuthenticationManager authenticationManager,
                          JWTUtil jwtUtil, UserServiceImpl userService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    /**
     * Register path
     *
     * @param user Object data
     * @return data
     */
    @PostMapping("/register")
    @ExecutionTime
    @Operation(summary = "Register user", description = "User registration service")
    public ResponseEntity<UserDTO> register(@RequestBody UserDTO user) throws UserExistException {
        UserDTO userDTO = userService.register(user);
        return new ResponseEntity<>(userDTO, HttpStatus.CREATED);
    }

    /**
     * Login path
     *
     * @param user whit data to login
     * @return token
     */
    @PostMapping("/login")
    @ExecutionTime
    @Operation(summary = "User login", description = "Service for user authentication and obtaining a JWT")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserDTO user) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
        );
        String token = jwtUtil.generateToken(user.getUsername());
        return new ResponseEntity<>(Map.of("token", token), HttpStatus.OK);
    }
}
