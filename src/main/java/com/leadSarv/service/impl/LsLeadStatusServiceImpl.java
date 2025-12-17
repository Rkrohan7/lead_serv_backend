package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadStatusDto;
import com.leadSarv.entity.LsLeadStatus;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadStatusRepository;
import com.leadSarv.service.LsLeadStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadStatusServiceImpl implements LsLeadStatusService {

    private final LsLeadStatusRepository repository;

    @Override
    public LsLeadStatusDto create(LsLeadStatusDto dto) {
        LsLeadStatus entity = new LsLeadStatus();
        entity.setLeadStatuse(dto.getLeadStatuse());
        entity.setLeadDesc(dto.getLeadDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadStatusDto getById(Long id) {
        LsLeadStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Status not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadStatusDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadStatusDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadStatusDto update(Long id, LsLeadStatusDto dto) {
        LsLeadStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Status not found with id: " + id));
        entity.setLeadStatuse(dto.getLeadStatuse());
        entity.setLeadDesc(dto.getLeadDesc());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Status not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadStatusDto mapToDto(LsLeadStatus entity) {
        LsLeadStatusDto dto = new LsLeadStatusDto();
        dto.setId(entity.getId());
        dto.setLeadStatuse(entity.getLeadStatuse());
        dto.setLeadDesc(entity.getLeadDesc());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
