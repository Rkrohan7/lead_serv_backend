package com.leadSarv.service.impl;

import com.leadSarv.dto.LsBookingAgreementStatusDto;
import com.leadSarv.entity.LsBookingAgreementStatus;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsBookingAgreementStatusRepository;
import com.leadSarv.service.LsBookingAgreementStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsBookingAgreementStatusServiceImpl implements LsBookingAgreementStatusService {

    private final LsBookingAgreementStatusRepository repository;

    @Override
    public LsBookingAgreementStatusDto create(LsBookingAgreementStatusDto dto) {
        LsBookingAgreementStatus entity = new LsBookingAgreementStatus();
        entity.setBookingAgreementStatus(dto.getBookingAgreementStatus());
        entity.setDescription(dto.getDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsBookingAgreementStatusDto getById(Long id) {
        LsBookingAgreementStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Agreement Status not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingAgreementStatusDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsBookingAgreementStatusDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsBookingAgreementStatusDto update(Long id, LsBookingAgreementStatusDto dto) {
        LsBookingAgreementStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Agreement Status not found with id: " + id));
        entity.setBookingAgreementStatus(dto.getBookingAgreementStatus());
        entity.setDescription(dto.getDesc());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsBookingAgreementStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Agreement Status not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsBookingAgreementStatusDto mapToDto(LsBookingAgreementStatus entity) {
        LsBookingAgreementStatusDto dto = new LsBookingAgreementStatusDto();
        dto.setId(entity.getId());
        dto.setBookingAgreementStatus(entity.getBookingAgreementStatus());
        dto.setDesc(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
