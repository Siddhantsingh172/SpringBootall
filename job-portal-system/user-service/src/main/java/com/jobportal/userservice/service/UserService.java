package com.jobportal.userservice.service;

import com.jobportal.userservice.dto.UserDTO;
import com.jobportal.userservice.entity.User;
import com.jobportal.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private UserEventPublisher publisher;

    public User register(UserDTO dto) {

        // Create user object
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        // Save in DB
        User savedUser = repository.save(user);

        // 🔥 Send event to RabbitMQ
        publisher.sendUserCreatedEvent("User Created: " + savedUser.getEmail());

        return savedUser;
    }
}