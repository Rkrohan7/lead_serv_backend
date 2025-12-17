package com.leadSarv.service.impl;

import com.leadSarv.dto.LsProjectStatusDto;
import com.leadSarv.entity.LsProjectStatus;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsProjectStatusRepository;
import com.leadSarv.service.LsProjectStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsProjectStatusServiceImpl implements LsProjectStatusService {

    private final LsProjectStatusRepository repository;

    @Override
    public LsProjectStatusDto create(LsProjectStatusDto dto) {
        LsProjectStatus entity = new LsProjectStatus();
        entity.setProjectStatus(dto.getProjectStatus());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsProjectStatusDto getById(Long id) {
        LsProjectStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Status not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectStatusDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectStatusDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsProjectStatusDto update(Long id, LsProjectStatusDto dto) {
        LsProjectStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Status not found with id: " + id));
        entity.setProjectStatus(dto.getProjectStatus());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsProjectStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Status not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsProjectStatusDto mapToDto(LsProjectStatus entity) {
        LsProjectStatusDto dto = new LsProjectStatusDto();
        dto.setId(entity.getId());
        dto.setProjectStatus(entity.getProjectStatus());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
