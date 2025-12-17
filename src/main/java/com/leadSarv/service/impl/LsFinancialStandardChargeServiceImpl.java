package com.leadSarv.service.impl;

import com.leadSarv.dto.LsFinancialStandardChargeDto;
import com.leadSarv.entity.LsFinancialStandardCharge;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsFinancialStandardChargeRepository;
import com.leadSarv.service.LsFinancialStandardChargeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsFinancialStandardChargeServiceImpl implements LsFinancialStandardChargeService {

    private final LsFinancialStandardChargeRepository repository;

    @Override
    public LsFinancialStandardChargeDto create(LsFinancialStandardChargeDto dto) {
        LsFinancialStandardCharge entity = new LsFinancialStandardCharge();
        entity.setStandardChargesName(dto.getStandardChargesName());
        entity.setCalculateBasedOn(dto.getCalculateBasedOn());
        entity.setTaxApplicable(dto.getTaxApplicable());
        entity.setMonthApplicable(dto.getMonthApplicable());
        entity.setTaxPercentage(dto.getTaxPercentage());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsFinancialStandardChargeDto getById(Long id) {
        LsFinancialStandardCharge entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Standard Charge not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsFinancialStandardChargeDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsFinancialStandardChargeDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsFinancialStandardChargeDto update(Long id, LsFinancialStandardChargeDto dto) {
        LsFinancialStandardCharge entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Standard Charge not found with id: " + id));
        entity.setStandardChargesName(dto.getStandardChargesName());
        entity.setCalculateBasedOn(dto.getCalculateBasedOn());
        entity.setTaxApplicable(dto.getTaxApplicable());
        entity.setMonthApplicable(dto.getMonthApplicable());
        entity.setTaxPercentage(dto.getTaxPercentage());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsFinancialStandardCharge entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Standard Charge not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsFinancialStandardChargeDto mapToDto(LsFinancialStandardCharge entity) {
        LsFinancialStandardChargeDto dto = new LsFinancialStandardChargeDto();
        dto.setId(entity.getId());
        dto.setStandardChargesName(entity.getStandardChargesName());
        dto.setCalculateBasedOn(entity.getCalculateBasedOn());
        dto.setTaxApplicable(entity.getTaxApplicable());
        dto.setMonthApplicable(entity.getMonthApplicable());
        dto.setTaxPercentage(entity.getTaxPercentage());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
