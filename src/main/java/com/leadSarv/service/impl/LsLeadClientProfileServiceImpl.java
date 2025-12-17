package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadClientProfileDto;
import com.leadSarv.entity.LsLeadClientProfile;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadClientProfileRepository;
import com.leadSarv.service.LsLeadClientProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadClientProfileServiceImpl implements LsLeadClientProfileService {

    private final LsLeadClientProfileRepository repository;

    @Override
    public LsLeadClientProfileDto create(LsLeadClientProfileDto dto) {
        LsLeadClientProfile entity = new LsLeadClientProfile();
        entity.setLeadClientProfile(dto.getLeadClientProfile());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadClientProfileDto getById(Long id) {
        LsLeadClientProfile entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Client Profile not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadClientProfileDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadClientProfileDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadClientProfileDto update(Long id, LsLeadClientProfileDto dto) {
        LsLeadClientProfile entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Client Profile not found with id: " + id));
        entity.setLeadClientProfile(dto.getLeadClientProfile());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadClientProfile entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Client Profile not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadClientProfileDto mapToDto(LsLeadClientProfile entity) {
        LsLeadClientProfileDto dto = new LsLeadClientProfileDto();
        dto.setId(entity.getId());
        dto.setLeadClientProfile(entity.getLeadClientProfile());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
