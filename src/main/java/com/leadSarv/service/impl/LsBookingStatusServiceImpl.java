package com.leadSarv.service.impl;

import com.leadSarv.dto.LsBookingStatusDto;
import com.leadSarv.entity.LsBookingStatus;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsBookingStatusRepository;
import com.leadSarv.service.LsBookingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsBookingStatusServiceImpl implements LsBookingStatusService {

    private final LsBookingStatusRepository repository;

    @Override
    public LsBookingStatusDto create(LsBookingStatusDto dto) {
        LsBookingStatus entity = new LsBookingStatus();
        entity.setBookingStatus(dto.getBookingStatus());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsBookingStatusDto getById(Long id) {
        LsBookingStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Status not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingStatusDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingStatusDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsBookingStatusDto update(Long id, LsBookingStatusDto dto) {
        LsBookingStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Status not found with id: " + id));
        entity.setBookingStatus(dto.getBookingStatus());
//        entity.setDesc(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsBookingStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Status not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsBookingStatusDto mapToDto(LsBookingStatus entity) {
        LsBookingStatusDto dto = new LsBookingStatusDto();
        dto.setId(entity.getId());
        dto.setBookingStatus(entity.getBookingStatus());
//        dto.setDesc(entity.getDesc());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
