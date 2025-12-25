package com.microservice.user_service.Service;

import com.microservice.user_service.AuthResponse;
import com.microservice.user_service.Dto.UserDto;

public interface UserService {

    // Register user and return JWT + user info
    AuthResponse register(UserDto dto);

    // Login user and return JWT + user info
    AuthResponse login(String email, String password);

    // Get user info by ID
    UserDto getUserById(Long id);
}
