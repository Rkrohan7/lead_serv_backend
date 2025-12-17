package com.leadSarv.service.impl;

import com.leadSarv.dto.LsLeadChannelSourceDto;
import com.leadSarv.entity.LsLeadChannelSource;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsLeadChannelSourceRepository;
import com.leadSarv.service.LsLeadChannelSourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsLeadChannelSourceServiceImpl implements LsLeadChannelSourceService {

    private final LsLeadChannelSourceRepository repository;

    @Override
    public LsLeadChannelSourceDto create(LsLeadChannelSourceDto dto) {
        LsLeadChannelSource entity = new LsLeadChannelSource();
        entity.setChannelSource(dto.getChannelSource());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsLeadChannelSourceDto getById(Long id) {
        LsLeadChannelSource entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Channel Source not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadChannelSourceDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsLeadChannelSourceDto> getActive() {
        return repository.findByStatus(1).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LsLeadChannelSourceDto update(Long id, LsLeadChannelSourceDto dto) {
        LsLeadChannelSource entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Channel Source not found with id: " + id));
        entity.setChannelSource(dto.getChannelSource());
        if (dto.getStatus() != null) {
            entity.setStatus(dto.getStatus());
        }
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsLeadChannelSource entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead Channel Source not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsLeadChannelSourceDto mapToDto(LsLeadChannelSource entity) {
        LsLeadChannelSourceDto dto = new LsLeadChannelSourceDto();
        dto.setId(entity.getId());
        dto.setChannelSource(entity.getChannelSource());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
