package com.leadSarv.service.impl;

import com.leadSarv.dto.LsBookingPaymentPlanDto;
import com.leadSarv.entity.LsBookingPaymentPlan;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsBookingPaymentPlanRepository;
import com.leadSarv.service.LsBookingPaymentPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsBookingPaymentPlanServiceImpl implements LsBookingPaymentPlanService {

    private final LsBookingPaymentPlanRepository repository;

    @Override
    public LsBookingPaymentPlanDto create(LsBookingPaymentPlanDto dto) {
        LsBookingPaymentPlan entity = new LsBookingPaymentPlan();
        entity.setMilestoneName(dto.getMilestoneName());
        entity.setPercentage(dto.getPercentage());
        entity.setCompletionDate(dto.getCompletionDate());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsBookingPaymentPlanDto getById(Long id) {
        LsBookingPaymentPlan entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Payment Plan not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingPaymentPlanDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingPaymentPlanDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsBookingPaymentPlanDto update(Long id, LsBookingPaymentPlanDto dto) {
        LsBookingPaymentPlan entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Payment Plan not found with id: " + id));
        entity.setMilestoneName(dto.getMilestoneName());
        entity.setPercentage(dto.getPercentage());
        entity.setCompletionDate(dto.getCompletionDate());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsBookingPaymentPlan entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Payment Plan not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsBookingPaymentPlanDto mapToDto(LsBookingPaymentPlan entity) {
        LsBookingPaymentPlanDto dto = new LsBookingPaymentPlanDto();
        dto.setId(entity.getId());
        dto.setMilestoneName(entity.getMilestoneName());
        dto.setPercentage(entity.getPercentage());
        dto.setCompletionDate(entity.getCompletionDate());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
