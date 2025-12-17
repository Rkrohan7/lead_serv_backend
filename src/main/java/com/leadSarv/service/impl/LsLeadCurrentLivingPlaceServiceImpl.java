package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadCurrentLivingPlaceDto;
import com.leadSarv.entity.LsLeadCurrentLivingPlace;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadCurrentLivingPlaceRepository;
import com.leadSarv.service.LsLeadCurrentLivingPlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadCurrentLivingPlaceServiceImpl implements LsLeadCurrentLivingPlaceService {

    private final LsLeadCurrentLivingPlaceRepository repository;

    @Override
    public LsLeadCurrentLivingPlaceDto create(LsLeadCurrentLivingPlaceDto dto) {
        LsLeadCurrentLivingPlace entity = new LsLeadCurrentLivingPlace();
        entity.setLeadCurrentLivingPlace(dto.getLeadCurrentLivingPlace());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadCurrentLivingPlaceDto getById(Long id) {
        LsLeadCurrentLivingPlace entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Current Living Place not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadCurrentLivingPlaceDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadCurrentLivingPlaceDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadCurrentLivingPlaceDto update(Long id, LsLeadCurrentLivingPlaceDto dto) {
        LsLeadCurrentLivingPlace entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Current Living Place not found with id: " + id));
        entity.setLeadCurrentLivingPlace(dto.getLeadCurrentLivingPlace());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadCurrentLivingPlace entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Current Living Place not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadCurrentLivingPlaceDto mapToDto(LsLeadCurrentLivingPlace entity) {
        LsLeadCurrentLivingPlaceDto dto = new LsLeadCurrentLivingPlaceDto();
        dto.setId(entity.getId());
        dto.setLeadCurrentLivingPlace(entity.getLeadCurrentLivingPlace());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
