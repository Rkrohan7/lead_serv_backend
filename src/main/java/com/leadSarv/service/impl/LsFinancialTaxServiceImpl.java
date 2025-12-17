package com.leadSarv.service.impl;

import com.leadSarv.dto.LsFinancialTaxDto;
import com.leadSarv.entity.LsFinancialTax;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsFinancialTaxRepository;
import com.leadSarv.service.LsFinancialTaxService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsFinancialTaxServiceImpl implements LsFinancialTaxService {

    private final LsFinancialTaxRepository repository;

    @Override
    public LsFinancialTaxDto create(LsFinancialTaxDto dto) {
        LsFinancialTax entity = new LsFinancialTax();
        entity.setTaxName(dto.getTaxName());
        entity.setTaxPercentage(dto.getTaxPercentage());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsFinancialTaxDto getById(Long id) {
        LsFinancialTax entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Tax not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsFinancialTaxDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsFinancialTaxDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsFinancialTaxDto update(Long id, LsFinancialTaxDto dto) {
        LsFinancialTax entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Tax not found with id: " + id));
        entity.setTaxName(dto.getTaxName());
        entity.setTaxPercentage(dto.getTaxPercentage());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsFinancialTax entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Tax not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsFinancialTaxDto mapToDto(LsFinancialTax entity) {
        LsFinancialTaxDto dto = new LsFinancialTaxDto();
        dto.setId(entity.getId());
        dto.setTaxName(entity.getTaxName());
        dto.setTaxPercentage(entity.getTaxPercentage());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
