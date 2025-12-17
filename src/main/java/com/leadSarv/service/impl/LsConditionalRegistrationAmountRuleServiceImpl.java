package com.leadSarv.service.impl;

import com.leadSarv.dto.LsConditionalRegistrationAmountRuleDto;
import com.leadSarv.entity.LsConditionalRegistrationAmountRule;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsConditionalRegistrationAmountRuleRepository;
import com.leadSarv.service.LsConditionalRegistrationAmountRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsConditionalRegistrationAmountRuleServiceImpl implements LsConditionalRegistrationAmountRuleService {

    private final LsConditionalRegistrationAmountRuleRepository repository;

    @Override
    public LsConditionalRegistrationAmountRuleDto create(LsConditionalRegistrationAmountRuleDto dto) {
        LsConditionalRegistrationAmountRule entity = new LsConditionalRegistrationAmountRule();
        entity.setConsiderationComparisinSign(dto.getConsiderationComparisinSign());
        entity.setConsiderationValue(dto.getConsiderationValue());
        entity.setCalculationMethod(dto.getCalculationMethod());
        entity.setPercentageValue(dto.getPercentageValue());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsConditionalRegistrationAmountRuleDto getById(Long id) {
        LsConditionalRegistrationAmountRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conditional Registration Amount Rule not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsConditionalRegistrationAmountRuleDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsConditionalRegistrationAmountRuleDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsConditionalRegistrationAmountRuleDto update(Long id, LsConditionalRegistrationAmountRuleDto dto) {
        LsConditionalRegistrationAmountRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conditional Registration Amount Rule not found with id: " + id));
        entity.setConsiderationComparisinSign(dto.getConsiderationComparisinSign());
        entity.setConsiderationValue(dto.getConsiderationValue());
        entity.setCalculationMethod(dto.getCalculationMethod());
        entity.setPercentageValue(dto.getPercentageValue());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsConditionalRegistrationAmountRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conditional Registration Amount Rule not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsConditionalRegistrationAmountRuleDto mapToDto(LsConditionalRegistrationAmountRule entity) {
        LsConditionalRegistrationAmountRuleDto dto = new LsConditionalRegistrationAmountRuleDto();
        dto.setId(entity.getId());
        dto.setConsiderationComparisinSign(entity.getConsiderationComparisinSign());
        dto.setConsiderationValue(entity.getConsiderationValue());
        dto.setCalculationMethod(entity.getCalculationMethod());
        dto.setPercentageValue(entity.getPercentageValue());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
