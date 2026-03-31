package com.foodexpress.auth.service;

import com.foodexpress.auth.dto.request.LoginRequest;
import com.foodexpress.auth.dto.request.RegisterRequest;
import com.foodexpress.auth.dto.response.ApiResponse;
import com.foodexpress.auth.dto.response.AuthResponse;

public interface AuthService {

    ApiResponse<AuthResponse> register(RegisterRequest request);

    ApiResponse<AuthResponse> login(LoginRequest request);
}
