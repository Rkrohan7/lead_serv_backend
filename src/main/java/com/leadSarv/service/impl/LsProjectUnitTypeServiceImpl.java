package com.leadSarv.service.impl;

import com.leadSarv.dto.LsProjectUnitTypeDto;
import com.leadSarv.entity.LsProjectUnitType;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsProjectUnitTypeRepository;
import com.leadSarv.service.LsProjectUnitTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsProjectUnitTypeServiceImpl implements LsProjectUnitTypeService {

    private final LsProjectUnitTypeRepository repository;

    @Override
    public LsProjectUnitTypeDto create(LsProjectUnitTypeDto dto) {
        LsProjectUnitType entity = new LsProjectUnitType();
        entity.setUnitType(dto.getUnitType());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsProjectUnitTypeDto getById(Long id) {
        LsProjectUnitType entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Unit Type not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectUnitTypeDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectUnitTypeDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsProjectUnitTypeDto update(Long id, LsProjectUnitTypeDto dto) {
        LsProjectUnitType entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Unit Type not found with id: " + id));
        entity.setUnitType(dto.getUnitType());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsProjectUnitType entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Unit Type not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsProjectUnitTypeDto mapToDto(LsProjectUnitType entity) {
        LsProjectUnitTypeDto dto = new LsProjectUnitTypeDto();
        dto.setId(entity.getId());
        dto.setUnitType(entity.getUnitType());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
