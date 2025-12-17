package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadPreferredLocationDto;
import com.leadSarv.entity.LsLeadPreferredLocation;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadPreferredLocationRepository;
import com.leadSarv.service.LsLeadPreferredLocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadPreferredLocationServiceImpl implements LsLeadPreferredLocationService {

    private final LsLeadPreferredLocationRepository repository;

    @Override
    public LsLeadPreferredLocationDto create(LsLeadPreferredLocationDto dto) {
        LsLeadPreferredLocation entity = new LsLeadPreferredLocation();
        entity.setLeadPreferredLocation(dto.getLeadPreferredLocation());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadPreferredLocationDto getById(Long id) {
        LsLeadPreferredLocation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Preferred Location not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadPreferredLocationDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadPreferredLocationDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadPreferredLocationDto update(Long id, LsLeadPreferredLocationDto dto) {
        LsLeadPreferredLocation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Preferred Location not found with id: " + id));
        entity.setLeadPreferredLocation(dto.getLeadPreferredLocation());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadPreferredLocation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Preferred Location not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadPreferredLocationDto mapToDto(LsLeadPreferredLocation entity) {
        LsLeadPreferredLocationDto dto = new LsLeadPreferredLocationDto();
        dto.setId(entity.getId());
        dto.setLeadPreferredLocation(entity.getLeadPreferredLocation());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
