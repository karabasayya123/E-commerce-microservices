package com.microservice.user_service.Controller;

import com.microservice.user_service.AuthResponse;
import com.microservice.user_service.LoginRequest;
import com.microservice.user_service.Dto.UserDto;
import com.microservice.user_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")

public class UserController {

    @Autowired
    private UserService service;

    // Register a new user and return JWT
    @PostMapping("/register")
    public AuthResponse register(@RequestBody UserDto dto) {
        return service.register(dto);  // service now returns AuthResponse with JWT
    }

    // Login and return JWT
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return service.login(request.getEmail(), request.getPassword());
    }


    // Get user info by ID (admin only or authenticated)
    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return service.getUserById(id);
    }
}
