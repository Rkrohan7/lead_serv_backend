package com.leadSarv.controller;

import com.leadSarv.dto.request.LoginRequest;
import com.leadSarv.dto.request.UserRegistrationRequest;
import com.leadSarv.dto.response.ApiResponse;
import com.leadSarv.dto.response.LoginResponse;
import com.leadSarv.dto.response.UserResponse;
import com.leadSarv.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse loginResponse = userService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", loginResponse));
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserResponse>> signup(@Valid @RequestBody UserRegistrationRequest request) {
        UserResponse userResponse = userService.signupUser(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully", userResponse));
    }
}
