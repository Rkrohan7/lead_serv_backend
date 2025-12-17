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
@RequestMapping("/api/admin/lead")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminLeadController {

    private final LsLeadChannelSourceService channelSourceService;
    private final LsLeadSourceNameService sourceNameService;
    private final LsLeadStatusService statusService;
    private final LsLeadSiteVisitStatusService siteVisitStatusService;
    private final LsLeadTaskPriorityService taskPriorityService;
    private final LsLeadBudgetService budgetService;
    private final LsLeadClientProfileService clientProfileService;
    private final LsLeadPreferredLocationService preferredLocationService;
    private final LsLeadCurrentLivingPlaceService currentLivingPlaceService;

    // ========== Channel Source ==========
    @PostMapping("/channel-source")
    public ResponseEntity<LsLeadChannelSourceDto> createChannelSource(@RequestBody LsLeadChannelSourceDto dto) {
        return new ResponseEntity<>(channelSourceService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/channel-source/{id}")
    public ResponseEntity<LsLeadChannelSourceDto> getChannelSourceById(@PathVariable Long id) {
        return ResponseEntity.ok(channelSourceService.getById(id));
    }

    @GetMapping("/channel-source")
    public ResponseEntity<List<LsLeadChannelSourceDto>> getAllChannelSources() {
        return ResponseEntity.ok(channelSourceService.getAll());
    }

    @GetMapping("/channel-source/active")
    public ResponseEntity<List<LsLeadChannelSourceDto>> getActiveChannelSources() {
        return ResponseEntity.ok(channelSourceService.getActive());
    }

    @PutMapping("/channel-source/{id}")
    public ResponseEntity<LsLeadChannelSourceDto> updateChannelSource(@PathVariable Long id, @RequestBody LsLeadChannelSourceDto dto) {
        return ResponseEntity.ok(channelSourceService.update(id, dto));
    }

    @DeleteMapping("/channel-source/{id}")
    public ResponseEntity<Void> deleteChannelSource(@PathVariable Long id) {
        channelSourceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Source Name ==========
    @PostMapping("/source-name")
    public ResponseEntity<LsLeadSourceNameDto> createSourceName(@RequestBody LsLeadSourceNameDto dto) {
        return new ResponseEntity<>(sourceNameService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/source-name/{id}")
    public ResponseEntity<LsLeadSourceNameDto> getSourceNameById(@PathVariable Long id) {
        return ResponseEntity.ok(sourceNameService.getById(id));
    }

    @GetMapping("/source-name")
    public ResponseEntity<List<LsLeadSourceNameDto>> getAllSourceNames() {
        return ResponseEntity.ok(sourceNameService.getAll());
    }

    @GetMapping("/source-name/active")
    public ResponseEntity<List<LsLeadSourceNameDto>> getActiveSourceNames() {
        return ResponseEntity.ok(sourceNameService.getActive());
    }

    @PutMapping("/source-name/{id}")
    public ResponseEntity<LsLeadSourceNameDto> updateSourceName(@PathVariable Long id, @RequestBody LsLeadSourceNameDto dto) {
        return ResponseEntity.ok(sourceNameService.update(id, dto));
    }

    @DeleteMapping("/source-name/{id}")
    public ResponseEntity<Void> deleteSourceName(@PathVariable Long id) {
        sourceNameService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Lead Status ==========
    @PostMapping("/status")
    public ResponseEntity<LsLeadStatusDto> createStatus(@RequestBody LsLeadStatusDto dto) {
        return new ResponseEntity<>(statusService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<LsLeadStatusDto> getStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(statusService.getById(id));
    }

    @GetMapping("/status")
    public ResponseEntity<List<LsLeadStatusDto>> getAllStatuses() {
        return ResponseEntity.ok(statusService.getAll());
    }

    @GetMapping("/status/active")
    public ResponseEntity<List<LsLeadStatusDto>> getActiveStatuses() {
        return ResponseEntity.ok(statusService.getActive());
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<LsLeadStatusDto> updateStatus(@PathVariable Long id, @RequestBody LsLeadStatusDto dto) {
        return ResponseEntity.ok(statusService.update(id, dto));
    }

    @DeleteMapping("/status/{id}")
    public ResponseEntity<Void> deleteStatus(@PathVariable Long id) {
        statusService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Site Visit Status ==========
    @PostMapping("/site-visit-status")
    public ResponseEntity<LsLeadSiteVisitStatusDto> createSiteVisitStatus(@RequestBody LsLeadSiteVisitStatusDto dto) {
        return new ResponseEntity<>(siteVisitStatusService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/site-visit-status/{id}")
    public ResponseEntity<LsLeadSiteVisitStatusDto> getSiteVisitStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(siteVisitStatusService.getById(id));
    }

    @GetMapping("/site-visit-status")
    public ResponseEntity<List<LsLeadSiteVisitStatusDto>> getAllSiteVisitStatuses() {
        return ResponseEntity.ok(siteVisitStatusService.getAll());
    }

    @GetMapping("/site-visit-status/active")
    public ResponseEntity<List<LsLeadSiteVisitStatusDto>> getActiveSiteVisitStatuses() {
        return ResponseEntity.ok(siteVisitStatusService.getActive());
    }

    @PutMapping("/site-visit-status/{id}")
    public ResponseEntity<LsLeadSiteVisitStatusDto> updateSiteVisitStatus(@PathVariable Long id, @RequestBody LsLeadSiteVisitStatusDto dto) {
        return ResponseEntity.ok(siteVisitStatusService.update(id, dto));
    }

    @DeleteMapping("/site-visit-status/{id}")
    public ResponseEntity<Void> deleteSiteVisitStatus(@PathVariable Long id) {
        siteVisitStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Task Priority ==========
    @PostMapping("/task-priority")
    public ResponseEntity<LsLeadTaskPriorityDto> createTaskPriority(@RequestBody LsLeadTaskPriorityDto dto) {
        return new ResponseEntity<>(taskPriorityService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/task-priority/{id}")
    public ResponseEntity<LsLeadTaskPriorityDto> getTaskPriorityById(@PathVariable Long id) {
        return ResponseEntity.ok(taskPriorityService.getById(id));
    }

    @GetMapping("/task-priority")
    public ResponseEntity<List<LsLeadTaskPriorityDto>> getAllTaskPriorities() {
        return ResponseEntity.ok(taskPriorityService.getAll());
    }

    @GetMapping("/task-priority/active")
    public ResponseEntity<List<LsLeadTaskPriorityDto>> getActiveTaskPriorities() {
        return ResponseEntity.ok(taskPriorityService.getActive());
    }

    @PutMapping("/task-priority/{id}")
    public ResponseEntity<LsLeadTaskPriorityDto> updateTaskPriority(@PathVariable Long id, @RequestBody LsLeadTaskPriorityDto dto) {
        return ResponseEntity.ok(taskPriorityService.update(id, dto));
    }

    @DeleteMapping("/task-priority/{id}")
    public ResponseEntity<Void> deleteTaskPriority(@PathVariable Long id) {
        taskPriorityService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Budget ==========
    @PostMapping("/budget")
    public ResponseEntity<LsLeadBudgetDto> createBudget(@RequestBody LsLeadBudgetDto dto) {
        return new ResponseEntity<>(budgetService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/budget/{id}")
    public ResponseEntity<LsLeadBudgetDto> getBudgetById(@PathVariable Long id) {
        return ResponseEntity.ok(budgetService.getById(id));
    }

    @GetMapping("/budget")
    public ResponseEntity<List<LsLeadBudgetDto>> getAllBudgets() {
        return ResponseEntity.ok(budgetService.getAll());
    }

    @GetMapping("/budget/active")
    public ResponseEntity<List<LsLeadBudgetDto>> getActiveBudgets() {
        return ResponseEntity.ok(budgetService.getActive());
    }

    @PutMapping("/budget/{id}")
    public ResponseEntity<LsLeadBudgetDto> updateBudget(@PathVariable Long id, @RequestBody LsLeadBudgetDto dto) {
        return ResponseEntity.ok(budgetService.update(id, dto));
    }

    @DeleteMapping("/budget/{id}")
    public ResponseEntity<Void> deleteBudget(@PathVariable Long id) {
        budgetService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Client Profile ==========
    @PostMapping("/client-profile")
    public ResponseEntity<LsLeadClientProfileDto> createClientProfile(@RequestBody LsLeadClientProfileDto dto) {
        return new ResponseEntity<>(clientProfileService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/client-profile/{id}")
    public ResponseEntity<LsLeadClientProfileDto> getClientProfileById(@PathVariable Long id) {
        return ResponseEntity.ok(clientProfileService.getById(id));
    }

    @GetMapping("/client-profile")
    public ResponseEntity<List<LsLeadClientProfileDto>> getAllClientProfiles() {
        return ResponseEntity.ok(clientProfileService.getAll());
    }

    @GetMapping("/client-profile/active")
    public ResponseEntity<List<LsLeadClientProfileDto>> getActiveClientProfiles() {
        return ResponseEntity.ok(clientProfileService.getActive());
    }

    @PutMapping("/client-profile/{id}")
    public ResponseEntity<LsLeadClientProfileDto> updateClientProfile(@PathVariable Long id, @RequestBody LsLeadClientProfileDto dto) {
        return ResponseEntity.ok(clientProfileService.update(id, dto));
    }

    @DeleteMapping("/client-profile/{id}")
    public ResponseEntity<Void> deleteClientProfile(@PathVariable Long id) {
        clientProfileService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Preferred Location ==========
    @PostMapping("/preferred-location")
    public ResponseEntity<LsLeadPreferredLocationDto> createPreferredLocation(@RequestBody LsLeadPreferredLocationDto dto) {
        return new ResponseEntity<>(preferredLocationService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/preferred-location/{id}")
    public ResponseEntity<LsLeadPreferredLocationDto> getPreferredLocationById(@PathVariable Long id) {
        return ResponseEntity.ok(preferredLocationService.getById(id));
    }

    @GetMapping("/preferred-location")
    public ResponseEntity<List<LsLeadPreferredLocationDto>> getAllPreferredLocations() {
        return ResponseEntity.ok(preferredLocationService.getAll());
    }

    @GetMapping("/preferred-location/active")
    public ResponseEntity<List<LsLeadPreferredLocationDto>> getActivePreferredLocations() {
        return ResponseEntity.ok(preferredLocationService.getActive());
    }

    @PutMapping("/preferred-location/{id}")
    public ResponseEntity<LsLeadPreferredLocationDto> updatePreferredLocation(@PathVariable Long id, @RequestBody LsLeadPreferredLocationDto dto) {
        return ResponseEntity.ok(preferredLocationService.update(id, dto));
    }

    @DeleteMapping("/preferred-location/{id}")
    public ResponseEntity<Void> deletePreferredLocation(@PathVariable Long id) {
        preferredLocationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Current Living Place ==========
    @PostMapping("/current-living-place")
    public ResponseEntity<LsLeadCurrentLivingPlaceDto> createCurrentLivingPlace(@RequestBody LsLeadCurrentLivingPlaceDto dto) {
        return new ResponseEntity<>(currentLivingPlaceService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/current-living-place/{id}")
    public ResponseEntity<LsLeadCurrentLivingPlaceDto> getCurrentLivingPlaceById(@PathVariable Long id) {
        return ResponseEntity.ok(currentLivingPlaceService.getById(id));
    }

    @GetMapping("/current-living-place")
    public ResponseEntity<List<LsLeadCurrentLivingPlaceDto>> getAllCurrentLivingPlaces() {
        return ResponseEntity.ok(currentLivingPlaceService.getAll());
    }

    @GetMapping("/current-living-place/active")
    public ResponseEntity<List<LsLeadCurrentLivingPlaceDto>> getActiveCurrentLivingPlaces() {
        return ResponseEntity.ok(currentLivingPlaceService.getActive());
    }

    @PutMapping("/current-living-place/{id}")
    public ResponseEntity<LsLeadCurrentLivingPlaceDto> updateCurrentLivingPlace(@PathVariable Long id, @RequestBody LsLeadCurrentLivingPlaceDto dto) {
        return ResponseEntity.ok(currentLivingPlaceService.update(id, dto));
    }

    @DeleteMapping("/current-living-place/{id}")
    public ResponseEntity<Void> deleteCurrentLivingPlace(@PathVariable Long id) {
        currentLivingPlaceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
