package com.example.demo.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository repo,
                       PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public String register(RegisterRequest request) {

        User user = new User(
                request.getName(),
                request.getEmail(),
                encoder.encode(request.getPassword())
        );

        repo.save(user);

        return "User Registered";
    }

    public User login(LoginRequest request) {

        User user = repo.findByEmail(request.getEmail())
                .orElseThrow();

        if (!encoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid Password");
        }

        return user;
    }
}