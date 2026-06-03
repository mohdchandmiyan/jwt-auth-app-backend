package com.example.demo.contoller;


import org.springframework.web.bind.annotation.*;

import com.example.demo.Config.JwtService;
import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import com.example.demo.service.AuthService;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService,
                          JwtService jwtService) {

        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        User user = authService.login(request);

        String token =
                jwtService.generateToken(user.getEmail());

        return new AuthResponse(token);
    }

    @GetMapping("/hello")
    public String hello() {
        return "JWT Secured API";
    }
}