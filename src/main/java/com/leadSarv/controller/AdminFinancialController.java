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
@RequestMapping("/api/admin/financial")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminFinancialController {

    private final LsFinancialTaxService taxService;
    private final LsFinancialStandardChargeService standardChargeService;
    private final LsFinancialCustomChargeService customChargeService;

    // ========== Tax ==========
    @PostMapping("/tax")
    public ResponseEntity<LsFinancialTaxDto> createTax(@RequestBody LsFinancialTaxDto dto) {
        return new ResponseEntity<>(taxService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/tax/{id}")
    public ResponseEntity<LsFinancialTaxDto> getTaxById(@PathVariable Long id) {
        return ResponseEntity.ok(taxService.getById(id));
    }

    @GetMapping("/tax")
    public ResponseEntity<List<LsFinancialTaxDto>> getAllTaxes() {
        return ResponseEntity.ok(taxService.getAll());
    }

    @GetMapping("/tax/active")
    public ResponseEntity<List<LsFinancialTaxDto>> getActiveTaxes() {
        return ResponseEntity.ok(taxService.getActive());
    }

    @PutMapping("/tax/{id}")
    public ResponseEntity<LsFinancialTaxDto> updateTax(@PathVariable Long id, @RequestBody LsFinancialTaxDto dto) {
        return ResponseEntity.ok(taxService.update(id, dto));
    }

    @DeleteMapping("/tax/{id}")
    public ResponseEntity<Void> deleteTax(@PathVariable Long id) {
        taxService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Standard Charge ==========
    @PostMapping("/standard-charge")
    public ResponseEntity<LsFinancialStandardChargeDto> createStandardCharge(@RequestBody LsFinancialStandardChargeDto dto) {
        return new ResponseEntity<>(standardChargeService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/standard-charge/{id}")
    public ResponseEntity<LsFinancialStandardChargeDto> getStandardChargeById(@PathVariable Long id) {
        return ResponseEntity.ok(standardChargeService.getById(id));
    }

    @GetMapping("/standard-charge")
    public ResponseEntity<List<LsFinancialStandardChargeDto>> getAllStandardCharges() {
        return ResponseEntity.ok(standardChargeService.getAll());
    }

    @GetMapping("/standard-charge/active")
    public ResponseEntity<List<LsFinancialStandardChargeDto>> getActiveStandardCharges() {
        return ResponseEntity.ok(standardChargeService.getActive());
    }

    @PutMapping("/standard-charge/{id}")
    public ResponseEntity<LsFinancialStandardChargeDto> updateStandardCharge(@PathVariable Long id, @RequestBody LsFinancialStandardChargeDto dto) {
        return ResponseEntity.ok(standardChargeService.update(id, dto));
    }

    @DeleteMapping("/standard-charge/{id}")
    public ResponseEntity<Void> deleteStandardCharge(@PathVariable Long id) {
        standardChargeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Custom Charge ==========
    @PostMapping("/custom-charge")
    public ResponseEntity<LsFinancialCustomChargeDto> createCustomCharge(@RequestBody LsFinancialCustomChargeDto dto) {
        return new ResponseEntity<>(customChargeService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/custom-charge/{id}")
    public ResponseEntity<LsFinancialCustomChargeDto> getCustomChargeById(@PathVariable Long id) {
        return ResponseEntity.ok(customChargeService.getById(id));
    }

    @GetMapping("/custom-charge")
    public ResponseEntity<List<LsFinancialCustomChargeDto>> getAllCustomCharges() {
        return ResponseEntity.ok(customChargeService.getAll());
    }

    @GetMapping("/custom-charge/active")
    public ResponseEntity<List<LsFinancialCustomChargeDto>> getActiveCustomCharges() {
        return ResponseEntity.ok(customChargeService.getActive());
    }

    @PutMapping("/custom-charge/{id}")
    public ResponseEntity<LsFinancialCustomChargeDto> updateCustomCharge(@PathVariable Long id, @RequestBody LsFinancialCustomChargeDto dto) {
        return ResponseEntity.ok(customChargeService.update(id, dto));
    }

    @DeleteMapping("/custom-charge/{id}")
    public ResponseEntity<Void> deleteCustomCharge(@PathVariable Long id) {
        customChargeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
