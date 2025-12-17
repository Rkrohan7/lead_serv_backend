package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadSourceNameDto;
import com.leadSarv.entity.LsLeadSourceName;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadSourceNameRepository;
import com.leadSarv.service.LsLeadSourceNameService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadSourceNameServiceImpl implements LsLeadSourceNameService {

    private final LsLeadSourceNameRepository repository;

    @Override
    public LsLeadSourceNameDto create(LsLeadSourceNameDto dto) {
        LsLeadSourceName entity = new LsLeadSourceName();
        entity.setSourseName(dto.getSourseName());
        entity.setSourseDetails(dto.getSourseDetails());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadSourceNameDto getById(Long id) {
        LsLeadSourceName entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Source Name not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadSourceNameDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadSourceNameDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadSourceNameDto update(Long id, LsLeadSourceNameDto dto) {
        LsLeadSourceName entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Source Name not found with id: " + id));
        entity.setSourseName(dto.getSourseName());
        entity.setSourseDetails(dto.getSourseDetails());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadSourceName entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Source Name not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadSourceNameDto mapToDto(LsLeadSourceName entity) {
        LsLeadSourceNameDto dto = new LsLeadSourceNameDto();
        dto.setId(entity.getId());
        dto.setSourseName(entity.getSourseName());
        dto.setSourseDetails(entity.getSourseDetails());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
