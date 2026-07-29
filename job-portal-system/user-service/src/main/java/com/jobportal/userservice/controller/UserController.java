package com.jobportal.userservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

import com.jobportal.userservice.dto.UserDTO;
import com.jobportal.userservice.entity.User;
import com.jobportal.userservice.security.JwtUtil;
import com.jobportal.userservice.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public UserController(UserService service,
                          AuthenticationManager authManager,
                          JwtUtil jwtUtil) {
        this.service = service;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserDTO dto) {
        return ResponseEntity.ok(service.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDTO dto) {

        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            dto.getEmail(),
                            dto.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(dto.getEmail());
        return ResponseEntity.ok(token);
    }
}