package com.leadSarv.service;

import com.leadSarv.dto.request.RoleRequest;
import com.leadSarv.dto.response.RoleResponse;

import java.util.List;

public interface RoleService {

    RoleResponse createRole(RoleRequest request, Long createdBy);

    RoleResponse getRoleById(Long id);

    List<RoleResponse> getAllRoles();

    List<RoleResponse> getActiveRoles();

    RoleResponse updateRole(Long id, RoleRequest request, Long updatedBy);

    void deleteRole(Long id, Long updatedBy);
}
