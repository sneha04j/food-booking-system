package com.foodexpress.auth.service;

import com.foodexpress.auth.config.JwtUtil;
import com.foodexpress.auth.dto.request.LoginRequest;
import com.foodexpress.auth.dto.request.RegisterRequest;
import com.foodexpress.auth.dto.response.ApiResponse;
import com.foodexpress.auth.dto.response.AuthResponse;
import com.foodexpress.auth.entity.User;
import com.foodexpress.auth.exception.EmailAlreadyExistsException;
import com.foodexpress.auth.exception.InvalidCredentialsException;
import com.foodexpress.auth.exception.ResourceNotFoundException;
import com.foodexpress.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public ApiResponse<AuthResponse> register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered: " + request.getEmail());
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setPhone(request.getPhone());          // ✅
        user.setAddress(request.getAddress());      // ✅

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        AuthResponse authResponse = new AuthResponse(
                token,
                user.getRole().name(),
                user.getEmail(),
                user.getName()
        );

        return ApiResponse.success(authResponse, "User registered successfully");
    }

    @Override
    public ApiResponse<AuthResponse> login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail());

        if (user == null) {
            throw new ResourceNotFoundException("No account found with email: " + request.getEmail());
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        AuthResponse authResponse = new AuthResponse(
                token,
                user.getRole().name(),
                user.getEmail(),
                user.getName()
                
        );

        return ApiResponse.success(authResponse, "Login successful");
    }
}
