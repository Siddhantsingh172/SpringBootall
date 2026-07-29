package com.cg.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cg.dto.Userdto;
import com.cg.entities.User;
import com.cg.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String registerUser(Userdto dto) {

        User user = new User();

        user.setUsername(dto.getUsername());

        // encode password
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        user.setRole(dto.getRole());

        userRepo.save(user);

        return "User Registered Successfully";
    }
}