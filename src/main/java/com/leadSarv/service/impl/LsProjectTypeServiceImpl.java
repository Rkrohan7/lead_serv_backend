package com.leadSarv.service.impl;

import com.leadSarv.dto.LsProjectTypeDto;
import com.leadSarv.entity.LsProjectType;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsProjectTypeRepository;
import com.leadSarv.service.LsProjectTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsProjectTypeServiceImpl implements LsProjectTypeService {

    private final LsProjectTypeRepository repository;

    @Override
    public LsProjectTypeDto create(LsProjectTypeDto dto) {
        LsProjectType entity = new LsProjectType();
        entity.setProjectType(dto.getProjectType());
        entity.setDesc(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsProjectTypeDto getById(Long id) {
        LsProjectType entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Type not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectTypeDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectTypeDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsProjectTypeDto update(Long id, LsProjectTypeDto dto) {
        LsProjectType entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Type not found with id: " + id));
        entity.setProjectType(dto.getProjectType());
        entity.setDesc(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsProjectType entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Type not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsProjectTypeDto mapToDto(LsProjectType entity) {
        LsProjectTypeDto dto = new LsProjectTypeDto();
        dto.setId(entity.getId());
        dto.setProjectType(entity.getProjectType());
        dto.setDesc(entity.getDesc());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
