package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadSiteVisitStatusDto;
import com.leadSarv.entity.LsLeadSiteVisitStatus;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadSiteVisitStatusRepository;
import com.leadSarv.service.LsLeadSiteVisitStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadSiteVisitStatusServiceImpl implements LsLeadSiteVisitStatusService {

    private final LsLeadSiteVisitStatusRepository repository;

    @Override
    public LsLeadSiteVisitStatusDto create(LsLeadSiteVisitStatusDto dto) {
        LsLeadSiteVisitStatus entity = new LsLeadSiteVisitStatus();
        entity.setSiteVisitStatus(dto.getSiteVisitStatus());
        entity.setSiteVisitStatusDesc(dto.getSiteVisitStatusDesc());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadSiteVisitStatusDto getById(Long id) {
        LsLeadSiteVisitStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Site Visit Status not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadSiteVisitStatusDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadSiteVisitStatusDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadSiteVisitStatusDto update(Long id, LsLeadSiteVisitStatusDto dto) {
        LsLeadSiteVisitStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Site Visit Status not found with id: " + id));
        entity.setSiteVisitStatus(dto.getSiteVisitStatus());
        entity.setSiteVisitStatusDesc(dto.getSiteVisitStatusDesc());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadSiteVisitStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Site Visit Status not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadSiteVisitStatusDto mapToDto(LsLeadSiteVisitStatus entity) {
        LsLeadSiteVisitStatusDto dto = new LsLeadSiteVisitStatusDto();
        dto.setId(entity.getId());
        dto.setSiteVisitStatus(entity.getSiteVisitStatus());
        dto.setSiteVisitStatusDesc(entity.getSiteVisitStatusDesc());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
