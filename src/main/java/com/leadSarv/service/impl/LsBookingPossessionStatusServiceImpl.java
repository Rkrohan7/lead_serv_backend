package com.leadSarv.service.impl;

import com.leadSarv.dto.LsBookingPossessionStatusDto;
import com.leadSarv.entity.LsBookingPossessionStatus;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsBookingPossessionStatusRepository;
import com.leadSarv.service.LsBookingPossessionStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsBookingPossessionStatusServiceImpl implements LsBookingPossessionStatusService {

    private final LsBookingPossessionStatusRepository repository;

    @Override
    public LsBookingPossessionStatusDto create(LsBookingPossessionStatusDto dto) {
        LsBookingPossessionStatus entity = new LsBookingPossessionStatus();
        entity.setPossessionStatus(dto.getPossessionStatus());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsBookingPossessionStatusDto getById(Long id) {
        LsBookingPossessionStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Possession Status not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingPossessionStatusDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingPossessionStatusDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsBookingPossessionStatusDto update(Long id, LsBookingPossessionStatusDto dto) {
        LsBookingPossessionStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Possession Status not found with id: " + id));
        entity.setPossessionStatus(dto.getPossessionStatus());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsBookingPossessionStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Possession Status not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsBookingPossessionStatusDto mapToDto(LsBookingPossessionStatus entity) {
        LsBookingPossessionStatusDto dto = new LsBookingPossessionStatusDto();
        dto.setId(entity.getId());
        dto.setPossessionStatus(entity.getPossessionStatus());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
