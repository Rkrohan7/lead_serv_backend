package com.leadSarv.service;

import com.leadSarv.dto.request.LoginRequest;
import com.leadSarv.dto.request.UserRegistrationRequest;
import com.leadSarv.dto.request.UserUpdateRequest;
import com.leadSarv.dto.response.LoginResponse;
import com.leadSarv.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse registerUser(UserRegistrationRequest request, Long createdBy);

    UserResponse signupUser(UserRegistrationRequest request);

    LoginResponse login(LoginRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();

    List<UserResponse> getActiveUsers();

    UserResponse updateUser(Long id, UserUpdateRequest request, Long updatedBy);

    void deleteUser(Long id, Long updatedBy);
}
