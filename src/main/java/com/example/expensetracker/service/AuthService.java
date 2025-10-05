package com.example.expensetracker.service;

import com.example.expensetracker.model.User;
import com.example.expensetracker.payload.JwtResponse;
import com.example.expensetracker.payload.LoginRequest;
import com.example.expensetracker.payload.RegisterRequest;
import com.example.expensetracker.repository.UserRepository;
import com.example.expensetracker.security.JwtUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    public JwtResponse register(RegisterRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new RuntimeException("Username already taken");
        }
        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        userRepository.save(user);
        String token = jwtUtils.generateJwtToken(user.getUsername());
        return new JwtResponse(token, "Bearer", user.getUsername());
    }

    public JwtResponse login(LoginRequest req) {
        User user = userRepository.findByUsername(req.getUsername()).orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtUtils.generateJwtToken(user.getUsername());
        return new JwtResponse(token, "Bearer", user.getUsername());
    }
}
