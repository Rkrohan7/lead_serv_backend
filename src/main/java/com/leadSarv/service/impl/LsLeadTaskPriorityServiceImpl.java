package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadTaskPriorityDto;
import com.leadSarv.entity.LsLeadTaskPriority;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadTaskPriorityRepository;
import com.leadSarv.service.LsLeadTaskPriorityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadTaskPriorityServiceImpl implements LsLeadTaskPriorityService {

    private final LsLeadTaskPriorityRepository repository;

    @Override
    public LsLeadTaskPriorityDto create(LsLeadTaskPriorityDto dto) {
        LsLeadTaskPriority entity = new LsLeadTaskPriority();
        entity.setTaskPriority(dto.getTaskPriority());
        entity.setTaskPriorityDesc(dto.getTaskPriorityDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadTaskPriorityDto getById(Long id) {
        LsLeadTaskPriority entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Task Priority not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadTaskPriorityDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadTaskPriorityDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadTaskPriorityDto update(Long id, LsLeadTaskPriorityDto dto) {
        LsLeadTaskPriority entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Task Priority not found with id: " + id));
        entity.setTaskPriority(dto.getTaskPriority());
        entity.setTaskPriorityDesc(dto.getTaskPriorityDesc());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadTaskPriority entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Task Priority not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadTaskPriorityDto mapToDto(LsLeadTaskPriority entity) {
        LsLeadTaskPriorityDto dto = new LsLeadTaskPriorityDto();
        dto.setId(entity.getId());
        dto.setTaskPriority(entity.getTaskPriority());
        dto.setTaskPriorityDesc(entity.getTaskPriorityDesc());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
