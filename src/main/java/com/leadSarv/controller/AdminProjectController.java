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
@RequestMapping("/api/admin/project")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminProjectController {

    private final LsProjectTypeService projectTypeService;
    private final LsProjectStatusService projectStatusService;
    private final LsProjectUnitTypeService unitTypeService;
    private final LsProjectInventoryStatusService inventoryStatusService;

    // ========== Project Type ==========
    @PostMapping("/type")
    public ResponseEntity<LsProjectTypeDto> createProjectType(@RequestBody LsProjectTypeDto dto) {
        return new ResponseEntity<>(projectTypeService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/type/{id}")
    public ResponseEntity<LsProjectTypeDto> getProjectTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(projectTypeService.getById(id));
    }

    @GetMapping("/type")
    public ResponseEntity<List<LsProjectTypeDto>> getAllProjectTypes() {
        return ResponseEntity.ok(projectTypeService.getAll());
    }

    @GetMapping("/type/active")
    public ResponseEntity<List<LsProjectTypeDto>> getActiveProjectTypes() {
        return ResponseEntity.ok(projectTypeService.getActive());
    }

    @PutMapping("/type/{id}")
    public ResponseEntity<LsProjectTypeDto> updateProjectType(@PathVariable Long id, @RequestBody LsProjectTypeDto dto) {
        return ResponseEntity.ok(projectTypeService.update(id, dto));
    }

    @DeleteMapping("/type/{id}")
    public ResponseEntity<Void> deleteProjectType(@PathVariable Long id) {
        projectTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Project Status ==========
    @PostMapping("/status")
    public ResponseEntity<LsProjectStatusDto> createProjectStatus(@RequestBody LsProjectStatusDto dto) {
        return new ResponseEntity<>(projectStatusService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<LsProjectStatusDto> getProjectStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(projectStatusService.getById(id));
    }

    @GetMapping("/status")
    public ResponseEntity<List<LsProjectStatusDto>> getAllProjectStatuses() {
        return ResponseEntity.ok(projectStatusService.getAll());
    }

    @GetMapping("/status/active")
    public ResponseEntity<List<LsProjectStatusDto>> getActiveProjectStatuses() {
        return ResponseEntity.ok(projectStatusService.getActive());
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<LsProjectStatusDto> updateProjectStatus(@PathVariable Long id, @RequestBody LsProjectStatusDto dto) {
        return ResponseEntity.ok(projectStatusService.update(id, dto));
    }

    @DeleteMapping("/status/{id}")
    public ResponseEntity<Void> deleteProjectStatus(@PathVariable Long id) {
        projectStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Unit Type ==========
    @PostMapping("/unit-type")
    public ResponseEntity<LsProjectUnitTypeDto> createUnitType(@RequestBody LsProjectUnitTypeDto dto) {
        return new ResponseEntity<>(unitTypeService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/unit-type/{id}")
    public ResponseEntity<LsProjectUnitTypeDto> getUnitTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(unitTypeService.getById(id));
    }

    @GetMapping("/unit-type")
    public ResponseEntity<List<LsProjectUnitTypeDto>> getAllUnitTypes() {
        return ResponseEntity.ok(unitTypeService.getAll());
    }

    @GetMapping("/unit-type/active")
    public ResponseEntity<List<LsProjectUnitTypeDto>> getActiveUnitTypes() {
        return ResponseEntity.ok(unitTypeService.getActive());
    }

    @PutMapping("/unit-type/{id}")
    public ResponseEntity<LsProjectUnitTypeDto> updateUnitType(@PathVariable Long id, @RequestBody LsProjectUnitTypeDto dto) {
        return ResponseEntity.ok(unitTypeService.update(id, dto));
    }

    @DeleteMapping("/unit-type/{id}")
    public ResponseEntity<Void> deleteUnitType(@PathVariable Long id) {
        unitTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Inventory Status ==========
    @PostMapping("/inventory-status")
    public ResponseEntity<LsProjectInventoryStatusDto> createInventoryStatus(@RequestBody LsProjectInventoryStatusDto dto) {
        return new ResponseEntity<>(inventoryStatusService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/inventory-status/{id}")
    public ResponseEntity<LsProjectInventoryStatusDto> getInventoryStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryStatusService.getById(id));
    }

    @GetMapping("/inventory-status")
    public ResponseEntity<List<LsProjectInventoryStatusDto>> getAllInventoryStatuses() {
        return ResponseEntity.ok(inventoryStatusService.getAll());
    }

    @GetMapping("/inventory-status/active")
    public ResponseEntity<List<LsProjectInventoryStatusDto>> getActiveInventoryStatuses() {
        return ResponseEntity.ok(inventoryStatusService.getActive());
    }

    @PutMapping("/inventory-status/{id}")
    public ResponseEntity<LsProjectInventoryStatusDto> updateInventoryStatus(@PathVariable Long id, @RequestBody LsProjectInventoryStatusDto dto) {
        return ResponseEntity.ok(inventoryStatusService.update(id, dto));
    }

    @DeleteMapping("/inventory-status/{id}")
    public ResponseEntity<Void> deleteInventoryStatus(@PathVariable Long id) {
        inventoryStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
