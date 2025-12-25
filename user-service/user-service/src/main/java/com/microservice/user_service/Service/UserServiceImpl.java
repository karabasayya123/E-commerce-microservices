package com.microservice.user_service.Service;

import com.microservice.user_service.AuthResponse;
import com.microservice.user_service.Dto.UserDto;
import com.microservice.user_service.Entity.UserEntity;
import com.microservice.user_service.JwtUtil;
import com.microservice.user_service.Repository.UserRepository;
import com.microservice.user_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtUtil jwtUtil; // Utility class to generate JWT

    @Autowired
    private PasswordEncoder passwordEncoder; // for hashing passwords

    @Override
    public AuthResponse register(UserDto dto) {
        UserEntity user = new UserEntity();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole("USER");

        UserEntity saved = repo.save(user);

        String token = jwtUtil.generateToken(saved.getEmail(), saved.getRole());

        AuthResponse response = new AuthResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setRole(saved.getRole());
        response.setToken(token);

        return response;
    }

    @Override
    public AuthResponse login(String email, String password) {
        UserEntity user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        AuthResponse response = new AuthResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setToken(token);

        return response;
    }

    @Override
    public UserDto getUserById(Long id) {
        UserEntity user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }
}
