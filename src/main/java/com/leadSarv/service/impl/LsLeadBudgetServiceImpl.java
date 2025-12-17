package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadBudgetDto;
import com.leadSarv.entity.LsLeadBudget;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadBudgetRepository;
import com.leadSarv.service.LsLeadBudgetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadBudgetServiceImpl implements LsLeadBudgetService {

    private final LsLeadBudgetRepository repository;

    @Override
    public LsLeadBudgetDto create(LsLeadBudgetDto dto) {
        LsLeadBudget entity = new LsLeadBudget();
        entity.setLeadBudget(dto.getLeadBudget());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadBudgetDto getById(Long id) {
        LsLeadBudget entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Budget not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadBudgetDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadBudgetDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadBudgetDto update(Long id, LsLeadBudgetDto dto) {
        LsLeadBudget entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Budget not found with id: " + id));
        entity.setLeadBudget(dto.getLeadBudget());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadBudget entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Budget not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadBudgetDto mapToDto(LsLeadBudget entity) {
        LsLeadBudgetDto dto = new LsLeadBudgetDto();
        dto.setId(entity.getId());
        dto.setLeadBudget(entity.getLeadBudget());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
