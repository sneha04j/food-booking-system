package com.foodexpress.user_service.service;

import com.foodexpress.user_service.dto.request.UserUpdateRequest;
import com.foodexpress.user_service.dto.response.ApiResponse;
import com.foodexpress.user_service.dto.response.UserResponse;
import com.foodexpress.user_service.entity.User;
import com.foodexpress.user_service.exception.ResourceNotFoundException;
import com.foodexpress.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getRole()
        );
    }

    @Override
    public ApiResponse<UserResponse> getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return ApiResponse.success(mapToResponse(user), "User fetched successfully");
    }

    @Override
    public ApiResponse<UserResponse> getUserByEmail(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new ResourceNotFoundException("User not found with email: " + email);
        }
        return ApiResponse.success(mapToResponse(user), "User fetched successfully");
    }

    @Override
    public ApiResponse<UserResponse> updateUser(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (request.getName() != null) user.setName(request.getName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getAddress() != null) user.setAddress(request.getAddress());

        userRepository.save(user);
        return ApiResponse.success(mapToResponse(user), "User updated successfully");
    }
    

    @Override
    public ApiResponse<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ApiResponse.success(users, "Users fetched successfully");
    }
    @Override
public void deleteUser(Long id) {
    User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

    userRepository.delete(user);
}
}
