package com.leadSarv.service.impl;

import com.leadSarv.dto.LsFinancialCustomChargeDto;
import com.leadSarv.entity.LsFinancialCustomCharge;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsFinancialCustomChargeRepository;
import com.leadSarv.service.LsFinancialCustomChargeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsFinancialCustomChargeServiceImpl implements LsFinancialCustomChargeService {

    private final LsFinancialCustomChargeRepository repository;

    @Override
    public LsFinancialCustomChargeDto create(LsFinancialCustomChargeDto dto) {
        LsFinancialCustomCharge entity = new LsFinancialCustomCharge();
        entity.setCustomChargesName(dto.getCustomChargesName());
        entity.setCalculateBasedOn(dto.getCalculateBasedOn());
        entity.setAddInAgreeGrandTotal(dto.getAddInAgreeGrandTotal());
        entity.setTaxApplicable(dto.getTaxApplicable());
        entity.setTaxPercentage(dto.getTaxPercentage());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsFinancialCustomChargeDto getById(Long id) {
        LsFinancialCustomCharge entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Custom Charge not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsFinancialCustomChargeDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsFinancialCustomChargeDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsFinancialCustomChargeDto update(Long id, LsFinancialCustomChargeDto dto) {
        LsFinancialCustomCharge entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Custom Charge not found with id: " + id));
        entity.setCustomChargesName(dto.getCustomChargesName());
        entity.setCalculateBasedOn(dto.getCalculateBasedOn());
        entity.setAddInAgreeGrandTotal(dto.getAddInAgreeGrandTotal());
        entity.setTaxApplicable(dto.getTaxApplicable());
        entity.setTaxPercentage(dto.getTaxPercentage());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsFinancialCustomCharge entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Custom Charge not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsFinancialCustomChargeDto mapToDto(LsFinancialCustomCharge entity) {
        LsFinancialCustomChargeDto dto = new LsFinancialCustomChargeDto();
        dto.setId(entity.getId());
        dto.setCustomChargesName(entity.getCustomChargesName());
        dto.setCalculateBasedOn(entity.getCalculateBasedOn());
        dto.setAddInAgreeGrandTotal(entity.getAddInAgreeGrandTotal());
        dto.setTaxApplicable(entity.getTaxApplicable());
        dto.setTaxPercentage(entity.getTaxPercentage());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
