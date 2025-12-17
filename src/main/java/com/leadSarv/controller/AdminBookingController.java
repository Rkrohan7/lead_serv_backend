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
@RequestMapping("/api/admin/booking")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminBookingController {

    private final LsBookingStatusService bookingStatusService;
    private final LsBookingAgreementStatusService agreementStatusService;
    private final LsBookingPossessionStatusService possessionStatusService;
    private final LsBookingPaymentPlanService paymentPlanService;

    // ========== Booking Status ==========
    @PostMapping("/status")
    public ResponseEntity<LsBookingStatusDto> createBookingStatus(@RequestBody LsBookingStatusDto dto) {
        return new ResponseEntity<>(bookingStatusService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<LsBookingStatusDto> getBookingStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingStatusService.getById(id));
    }

    @GetMapping("/status")
    public ResponseEntity<List<LsBookingStatusDto>> getAllBookingStatuses() {
        return ResponseEntity.ok(bookingStatusService.getAll());
    }

    @GetMapping("/status/active")
    public ResponseEntity<List<LsBookingStatusDto>> getActiveBookingStatuses() {
        return ResponseEntity.ok(bookingStatusService.getActive());
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<LsBookingStatusDto> updateBookingStatus(@PathVariable Long id, @RequestBody LsBookingStatusDto dto) {
        return ResponseEntity.ok(bookingStatusService.update(id, dto));
    }

    @DeleteMapping("/status/{id}")
    public ResponseEntity<Void> deleteBookingStatus(@PathVariable Long id) {
        bookingStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Agreement Status ==========
    @PostMapping("/agreement-status")
    public ResponseEntity<LsBookingAgreementStatusDto> createAgreementStatus(@RequestBody LsBookingAgreementStatusDto dto) {
        return new ResponseEntity<>(agreementStatusService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/agreement-status/{id}")
    public ResponseEntity<LsBookingAgreementStatusDto> getAgreementStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(agreementStatusService.getById(id));
    }

    @GetMapping("/agreement-status")
    public ResponseEntity<List<LsBookingAgreementStatusDto>> getAllAgreementStatuses() {
        return ResponseEntity.ok(agreementStatusService.getAll());
    }

    @GetMapping("/agreement-status/active")
    public ResponseEntity<List<LsBookingAgreementStatusDto>> getActiveAgreementStatuses() {
        return ResponseEntity.ok(agreementStatusService.getActive());
    }

    @PutMapping("/agreement-status/{id}")
    public ResponseEntity<LsBookingAgreementStatusDto> updateAgreementStatus(@PathVariable Long id, @RequestBody LsBookingAgreementStatusDto dto) {
        return ResponseEntity.ok(agreementStatusService.update(id, dto));
    }

    @DeleteMapping("/agreement-status/{id}")
    public ResponseEntity<Void> deleteAgreementStatus(@PathVariable Long id) {
        agreementStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Possession Status ==========
    @PostMapping("/possession-status")
    public ResponseEntity<LsBookingPossessionStatusDto> createPossessionStatus(@RequestBody LsBookingPossessionStatusDto dto) {
        return new ResponseEntity<>(possessionStatusService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/possession-status/{id}")
    public ResponseEntity<LsBookingPossessionStatusDto> getPossessionStatusById(@PathVariable Long id) {
        return ResponseEntity.ok(possessionStatusService.getById(id));
    }

    @GetMapping("/possession-status")
    public ResponseEntity<List<LsBookingPossessionStatusDto>> getAllPossessionStatuses() {
        return ResponseEntity.ok(possessionStatusService.getAll());
    }

    @GetMapping("/possession-status/active")
    public ResponseEntity<List<LsBookingPossessionStatusDto>> getActivePossessionStatuses() {
        return ResponseEntity.ok(possessionStatusService.getActive());
    }

    @PutMapping("/possession-status/{id}")
    public ResponseEntity<LsBookingPossessionStatusDto> updatePossessionStatus(@PathVariable Long id, @RequestBody LsBookingPossessionStatusDto dto) {
        return ResponseEntity.ok(possessionStatusService.update(id, dto));
    }

    @DeleteMapping("/possession-status/{id}")
    public ResponseEntity<Void> deletePossessionStatus(@PathVariable Long id) {
        possessionStatusService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ========== Payment Plan ==========
    @PostMapping("/payment-plan")
    public ResponseEntity<LsBookingPaymentPlanDto> createPaymentPlan(@RequestBody LsBookingPaymentPlanDto dto) {
        return new ResponseEntity<>(paymentPlanService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/payment-plan/{id}")
    public ResponseEntity<LsBookingPaymentPlanDto> getPaymentPlanById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentPlanService.getById(id));
    }

    @GetMapping("/payment-plan")
    public ResponseEntity<List<LsBookingPaymentPlanDto>> getAllPaymentPlans() {
        return ResponseEntity.ok(paymentPlanService.getAll());
    }

    @GetMapping("/payment-plan/active")
    public ResponseEntity<List<LsBookingPaymentPlanDto>> getActivePaymentPlans() {
        return ResponseEntity.ok(paymentPlanService.getActive());
    }

    @PutMapping("/payment-plan/{id}")
    public ResponseEntity<LsBookingPaymentPlanDto> updatePaymentPlan(@PathVariable Long id, @RequestBody LsBookingPaymentPlanDto dto) {
        return ResponseEntity.ok(paymentPlanService.update(id, dto));
    }

    @DeleteMapping("/payment-plan/{id}")
    public ResponseEntity<Void> deletePaymentPlan(@PathVariable Long id) {
        paymentPlanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
