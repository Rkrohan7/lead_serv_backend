package com.leadSarv.controller;

import com.leadSarv.dto.*;
import com.leadSarv.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/user")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final LsUserRoleMenuAccessService roleMenuAccessService;
    private final LsUserDesignationService designationService;

    // ========== Role Menu Access ==========
    @PostMapping("/role-menu-access")
    public ResponseEntity<LsUserRoleMenuAccessDto> createRoleMenuAccess(@RequestBody LsUserRoleMenuAccessDto dto) {
        return new ResponseEntity<>(roleMenuAccessService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/role-menu-access/{id}")
    public ResponseEntity<LsUserRoleMenuAccessDto> getRoleMenuAccessById(@PathVariable Long id) {
        return ResponseEntity.ok(roleMenuAccessService.getById(id));
    }

    @GetMapping("/role-menu-access")
    public ResponseEntity<List<LsUserRoleMenuAccessDto>> getAllRoleMenuAccesses() {
        return ResponseEntity.ok(roleMenuAccessService.getAll());
    }

    @GetMapping("/role-menu-access/active")
    public ResponseEntity<List<LsUserRoleMenuAccessDto>> getActiveRoleMenuAccesses() {
        return ResponseEntity.ok(roleMenuAccessService.getActive());
    }

    @GetMapping("/role-menu-access/by-role/{roleName}")
    public ResponseEntity<List<LsUserRoleMenuAccessDto>> getRoleMenuAccessByRoleName(@PathVariable String roleName) {
        return ResponseEntity.ok(roleMenuAccessService.getByRoleName(roleName));
    }

    @PutMapping("/role-menu-access/{id}")
    public ResponseEntity<LsUserRoleMenuAccessDto> updateRoleMenuAccess(@PathVariable Long id, @RequestBody LsUserRoleMenuAccessDto dto) {
        return ResponseEntity.ok(roleMenuAccessService.update(id, dto));
    }

    @DeleteMapping("/role-menu-access/{id}")
    public ResponseEntity<Void> deleteRoleMenuAccess(@PathVariable Long id) {
        roleMenuAccessService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Designation ==========
    @PostMapping("/designation")
    public ResponseEntity<LsUserDesignationDto> createDesignation(@RequestBody LsUserDesignationDto dto) {
        return new ResponseEntity<>(designationService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/designation/{id}")
    public ResponseEntity<LsUserDesignationDto> getDesignationById(@PathVariable Long id) {
        return ResponseEntity.ok(designationService.getById(id));
    }

    @GetMapping("/designation")
    public ResponseEntity<List<LsUserDesignationDto>> getAllDesignations() {
        return ResponseEntity.ok(designationService.getAll());
    }

    @GetMapping("/designation/active")
    public ResponseEntity<List<LsUserDesignationDto>> getActiveDesignations() {
        return ResponseEntity.ok(designationService.getActive());
    }

    @PutMapping("/designation/{id}")
    public ResponseEntity<LsUserDesignationDto> updateDesignation(@PathVariable Long id, @RequestBody LsUserDesignationDto dto) {
        return ResponseEntity.ok(designationService.update(id, dto));
    }

    @DeleteMapping("/designation/{id}")
    public ResponseEntity<Void> deleteDesignation(@PathVariable Long id) {
        designationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
