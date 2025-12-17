package com.leadSarv.service.impl;

import com.leadSarv.dto.LsProjectInventoryStatusDto;
import com.leadSarv.entity.LsProjectInventoryStatus;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsProjectInventoryStatusRepository;
import com.leadSarv.service.LsProjectInventoryStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsProjectInventoryStatusServiceImpl implements LsProjectInventoryStatusService {

    private final LsProjectInventoryStatusRepository repository;

    @Override
    public LsProjectInventoryStatusDto create(LsProjectInventoryStatusDto dto) {
        LsProjectInventoryStatus entity = new LsProjectInventoryStatus();
        entity.setInventoryStatus(dto.getInventoryStatus());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsProjectInventoryStatusDto getById(Long id) {
        LsProjectInventoryStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Inventory Status not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectInventoryStatusDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsProjectInventoryStatusDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsProjectInventoryStatusDto update(Long id, LsProjectInventoryStatusDto dto) {
        LsProjectInventoryStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Inventory Status not found with id: " + id));
        entity.setInventoryStatus(dto.getInventoryStatus());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsProjectInventoryStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Inventory Status not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsProjectInventoryStatusDto mapToDto(LsProjectInventoryStatus entity) {
        LsProjectInventoryStatusDto dto = new LsProjectInventoryStatusDto();
        dto.setId(entity.getId());
        dto.setInventoryStatus(entity.getInventoryStatus());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
