package com.leadSarv.service.impl;

import com.leadSarv.dto.request.RoleRequest;
import com.leadSarv.dto.response.RoleResponse;
import com.leadSarv.entity.LsRole;
import com.leadSarv.exception.ResourceAlreadyExistsException;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsRoleRepository;
import com.leadSarv.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

    private final LsRoleRepository roleRepository;

    @Override
    public RoleResponse createRole(RoleRequest request, Long createdBy) {
        if (roleRepository.existsByRoleName(request.getRoleName())) {
            throw new ResourceAlreadyExistsException("Role with name '" + request.getRoleName() + "' already exists");
        }

        LsRole role = LsRole.builder()
                .roleName(request.getRoleName())
                .roleDescription(request.getRoleDescription())
                .status(request.getStatus() != null ? request.getStatus() : 1)
                .createdBy(createdBy)
                .build();

        LsRole savedRole = roleRepository.save(role);
        return mapToResponse(savedRole);
    }

    @Override
    @Transactional(readOnly = true)
    public RoleResponse getRoleById(Long id) {
        LsRole role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        return mapToResponse(role);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getActiveRoles() {
        return roleRepository.findByStatus(1).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public RoleResponse updateRole(Long id, RoleRequest request, Long updatedBy) {
        LsRole role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));

        if (request.getRoleName() != null && !request.getRoleName().equals(role.getRoleName())) {
            if (roleRepository.existsByRoleName(request.getRoleName())) {
                throw new ResourceAlreadyExistsException("Role with name '" + request.getRoleName() + "' already exists");
            }
            role.setRoleName(request.getRoleName());
        }

        if (request.getRoleDescription() != null) {
            role.setRoleDescription(request.getRoleDescription());
        }

        if (request.getStatus() != null) {
            role.setStatus(request.getStatus());
        }

        role.setUpdatedBy(updatedBy);

        LsRole updatedRole = roleRepository.save(role);
        return mapToResponse(updatedRole);
    }

    @Override
    public void deleteRole(Long id, Long updatedBy) {
        LsRole role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));

        role.setStatus(0);
        role.setUpdatedBy(updatedBy);
        roleRepository.save(role);
    }

    private RoleResponse mapToResponse(LsRole role) {
        return RoleResponse.builder()
                .id(role.getId())
                .roleName(role.getRoleName())
                .roleDescription(role.getRoleDescription())
                .createdOn(role.getCreatedOn())
                .createdBy(role.getCreatedBy())
                .updatedOn(role.getUpdatedOn())
                .updatedBy(role.getUpdatedBy())
                .status(role.getStatus())
                .build();
    }
}
