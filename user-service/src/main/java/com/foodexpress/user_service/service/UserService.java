package com.foodexpress.user_service.service;

import com.foodexpress.user_service.dto.request.UserUpdateRequest;
import com.foodexpress.user_service.dto.response.ApiResponse;
import com.foodexpress.user_service.dto.response.UserResponse;

import java.util.List;

public interface UserService {


    ApiResponse<UserResponse> getUserById(Long id);

    ApiResponse<UserResponse> getUserByEmail(String email);

    ApiResponse<UserResponse> updateUser(Long id, UserUpdateRequest request);

    ApiResponse<List<UserResponse>> getAllUsers();
    void deleteUser(Long id);
}
