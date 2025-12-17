package com.leadSarv.service.impl;

import com.leadSarv.dto.LsConditionalStampDutyRuleDto;
import com.leadSarv.entity.LsConditionalStampDutyRule;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsConditionalStampDutyRuleRepository;
import com.leadSarv.service.LsConditionalStampDutyRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsConditionalStampDutyRuleServiceImpl implements LsConditionalStampDutyRuleService {

    private final LsConditionalStampDutyRuleRepository repository;

    @Override
    public LsConditionalStampDutyRuleDto create(LsConditionalStampDutyRuleDto dto) {
        LsConditionalStampDutyRule entity = new LsConditionalStampDutyRule();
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
    public LsConditionalStampDutyRuleDto getById(Long id) {
        LsConditionalStampDutyRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conditional Stamp Duty Rule not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsConditionalStampDutyRuleDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsConditionalStampDutyRuleDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsConditionalStampDutyRuleDto update(Long id, LsConditionalStampDutyRuleDto dto) {
        LsConditionalStampDutyRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conditional Stamp Duty Rule not found with id: " + id));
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
        LsConditionalStampDutyRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conditional Stamp Duty Rule not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsConditionalStampDutyRuleDto mapToDto(LsConditionalStampDutyRule entity) {
        LsConditionalStampDutyRuleDto dto = new LsConditionalStampDutyRuleDto();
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
