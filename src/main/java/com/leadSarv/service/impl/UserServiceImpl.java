package com.leadSarv.service.impl;

import com.leadSarv.dto.request.LoginRequest;
import com.leadSarv.dto.request.UserRegistrationRequest;
import com.leadSarv.dto.request.UserUpdateRequest;
import com.leadSarv.dto.response.LoginResponse;
import com.leadSarv.dto.response.RoleResponse;
import com.leadSarv.dto.response.UserBasicResponse;
import com.leadSarv.dto.response.UserResponse;
import com.leadSarv.entity.LsRole;
import com.leadSarv.entity.LsUser;
import com.leadSarv.exception.BadRequestException;
import com.leadSarv.exception.ResourceAlreadyExistsException;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.jwt.JwtUtil;
import com.leadSarv.repository.LsRoleRepository;
import com.leadSarv.repository.LsUserRepository;
import com.leadSarv.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final LsUserRepository userRepository;
    private final LsRoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @Override
    public UserResponse registerUser(UserRegistrationRequest request, Long createdBy) {
        return createUser(request, createdBy);
    }

    @Override
    public UserResponse signupUser(UserRegistrationRequest request) {
        return createUser(request, null);
    }

    private UserResponse createUser(UserRegistrationRequest request, Long createdBy) {
        validateUniqueFields(request, null);

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException("Password and confirm password do not match");
        }

        LsRole role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + request.getRoleId()));

        LsUser reportingToUser = null;
        if (request.getReportingTo() != null) {
            reportingToUser = userRepository.findById(request.getReportingTo())
                    .orElseThrow(() -> new ResourceNotFoundException("Reporting user not found with id: " + request.getReportingTo()));
        }

        LsUser user = LsUser.builder()
                .fullName(request.getFullName())
                .username(request.getUsername())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .password(passwordEncoder.encode(request.getPassword()))
                .confirmPassword(passwordEncoder.encode(request.getConfirmPassword()))
                .role(role)
                .reportingTo(reportingToUser)
                .createdBy(createdBy)
                .status(1)
                .build();

        LsUser savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );


        SecurityContextHolder.getContext().setAuthentication(authentication);

        LsUser user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + request.getUsername()));

        if (user.getStatus() != 1) {
            throw new BadRequestException("User account is inactive");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getId(), user.getRole().getRoleName());
        UserResponse userResponse = mapToResponse(user);

        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .expiresIn(jwtUtil.getExpirationTime())
                .user(userResponse)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        LsUser user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return mapToResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getActiveUsers() {
        return userRepository.findByStatus(1).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse updateUser(Long id, UserUpdateRequest request, Long updatedBy) {
        LsUser user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(request.getEmail())) {
                throw new ResourceAlreadyExistsException("Email '" + request.getEmail() + "' is already in use");
            }
            user.setEmail(request.getEmail());
        }

        if (request.getMobileNumber() != null && !request.getMobileNumber().equals(user.getMobileNumber())) {
            if (userRepository.existsByMobileNumber(request.getMobileNumber())) {
                throw new ResourceAlreadyExistsException("Mobile number '" + request.getMobileNumber() + "' is already in use");
            }
            user.setMobileNumber(request.getMobileNumber());
        }

        if (request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }

        if (request.getRoleId() != null) {
            LsRole role = roleRepository.findById(request.getRoleId())
                    .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + request.getRoleId()));
            user.setRole(role);
        }

        if (request.getReportingTo() != null) {
            LsUser reportingToUser = userRepository.findById(request.getReportingTo())
                    .orElseThrow(() -> new ResourceNotFoundException("Reporting user not found with id: " + request.getReportingTo()));
            user.setReportingTo(reportingToUser);
        }

        if (request.getStatus() != null) {
            user.setStatus(request.getStatus());
        }

        user.setUpdatedBy(updatedBy);

        LsUser updatedUser = userRepository.save(user);
        return mapToResponse(updatedUser);
    }

    @Override
    public void deleteUser(Long id, Long updatedBy) {
        LsUser user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setStatus(0);
        user.setUpdatedBy(updatedBy);
        userRepository.save(user);
    }

    private void validateUniqueFields(UserRegistrationRequest request, Long excludeUserId) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResourceAlreadyExistsException("Username '" + request.getUsername() + "' is already taken");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException("Email '" + request.getEmail() + "' is already in use");
        }

        if (request.getMobileNumber() != null && userRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new ResourceAlreadyExistsException("Mobile number '" + request.getMobileNumber() + "' is already in use");
        }
    }

    private UserResponse mapToResponse(LsUser user) {
        UserResponse.UserResponseBuilder builder = UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .username(user.getUsername())
                .email(user.getEmail())
                .mobileNumber(user.getMobileNumber())
                .createdOn(user.getCreatedOn())
                .createdBy(user.getCreatedBy())
                .updatedOn(user.getUpdatedOn())
                .updatedBy(user.getUpdatedBy())
                .status(user.getStatus());

        if (user.getRole() != null) {
            builder.role(RoleResponse.builder()
                    .id(user.getRole().getId())
                    .roleName(user.getRole().getRoleName())
                    .roleDescription(user.getRole().getRoleDescription())
                    .status(user.getRole().getStatus())
                    .build());
        }

        if (user.getReportingTo() != null) {
            builder.reportingTo(UserBasicResponse.builder()
                    .id(user.getReportingTo().getId())
                    .fullName(user.getReportingTo().getFullName())
                    .username(user.getReportingTo().getUsername())
                    .email(user.getReportingTo().getEmail())
                    .build());
        }

        return builder.build();
    }
}
