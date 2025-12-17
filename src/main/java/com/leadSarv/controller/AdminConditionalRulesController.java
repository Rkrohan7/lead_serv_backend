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
@RequestMapping("/api/admin/conditional-rules")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminConditionalRulesController {

    private final LsConditionalStampDutyRuleService stampDutyRuleService;
    private final LsConditionalRegistrationAmountRuleService registrationAmountRuleService;

    // ========== Stamp Duty Rules ==========
    @PostMapping("/stamp-duty")
    public ResponseEntity<LsConditionalStampDutyRuleDto> createStampDutyRule(@RequestBody LsConditionalStampDutyRuleDto dto) {
        return new ResponseEntity<>(stampDutyRuleService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/stamp-duty/{id}")
    public ResponseEntity<LsConditionalStampDutyRuleDto> getStampDutyRuleById(@PathVariable Long id) {
        return ResponseEntity.ok(stampDutyRuleService.getById(id));
    }

    @GetMapping("/stamp-duty")
    public ResponseEntity<List<LsConditionalStampDutyRuleDto>> getAllStampDutyRules() {
        return ResponseEntity.ok(stampDutyRuleService.getAll());
    }

    @GetMapping("/stamp-duty/active")
    public ResponseEntity<List<LsConditionalStampDutyRuleDto>> getActiveStampDutyRules() {
        return ResponseEntity.ok(stampDutyRuleService.getActive());
    }

    @PutMapping("/stamp-duty/{id}")
    public ResponseEntity<LsConditionalStampDutyRuleDto> updateStampDutyRule(@PathVariable Long id, @RequestBody LsConditionalStampDutyRuleDto dto) {
        return ResponseEntity.ok(stampDutyRuleService.update(id, dto));
    }

    @DeleteMapping("/stamp-duty/{id}")
    public ResponseEntity<Void> deleteStampDutyRule(@PathVariable Long id) {
        stampDutyRuleService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Registration Amount Rules ==========
    @PostMapping("/registration-amount")
    public ResponseEntity<LsConditionalRegistrationAmountRuleDto> createRegistrationAmountRule(@RequestBody LsConditionalRegistrationAmountRuleDto dto) {
        return new ResponseEntity<>(registrationAmountRuleService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/registration-amount/{id}")
    public ResponseEntity<LsConditionalRegistrationAmountRuleDto> getRegistrationAmountRuleById(@PathVariable Long id) {
        return ResponseEntity.ok(registrationAmountRuleService.getById(id));
    }

    @GetMapping("/registration-amount")
    public ResponseEntity<List<LsConditionalRegistrationAmountRuleDto>> getAllRegistrationAmountRules() {
        return ResponseEntity.ok(registrationAmountRuleService.getAll());
    }

    @GetMapping("/registration-amount/active")
    public ResponseEntity<List<LsConditionalRegistrationAmountRuleDto>> getActiveRegistrationAmountRules() {
        return ResponseEntity.ok(registrationAmountRuleService.getActive());
    }

    @PutMapping("/registration-amount/{id}")
    public ResponseEntity<LsConditionalRegistrationAmountRuleDto> updateRegistrationAmountRule(@PathVariable Long id, @RequestBody LsConditionalRegistrationAmountRuleDto dto) {
        return ResponseEntity.ok(registrationAmountRuleService.update(id, dto));
    }

    @DeleteMapping("/registration-amount/{id}")
    public ResponseEntity<Void> deleteRegistrationAmountRule(@PathVariable Long id) {
        registrationAmountRuleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
