package com.leadSarv.service.impl;

import com.leadSarv.dto.LsUserDesignationDto;
import com.leadSarv.entity.LsUserDesignation;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsUserDesignationRepository;
import com.leadSarv.service.LsUserDesignationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsUserDesignationServiceImpl implements LsUserDesignationService {

    private final LsUserDesignationRepository repository;

    @Override
    public LsUserDesignationDto create(LsUserDesignationDto dto) {
        LsUserDesignation entity = new LsUserDesignation();
        entity.setDesignationName(dto.getDesignationName());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsUserDesignationDto getById(Long id) {
        LsUserDesignation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Designation not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsUserDesignationDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsUserDesignationDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsUserDesignationDto update(Long id, LsUserDesignationDto dto) {
        LsUserDesignation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Designation not found with id: " + id));
        entity.setDesignationName(dto.getDesignationName());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsUserDesignation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Designation not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsUserDesignationDto mapToDto(LsUserDesignation entity) {
        LsUserDesignationDto dto = new LsUserDesignationDto();
        dto.setId(entity.getId());
        dto.setDesignationName(entity.getDesignationName());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
