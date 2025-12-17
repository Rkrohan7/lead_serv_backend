package com.leadSarv.service.impl;

import com.leadSarv.dto.LsUserRoleMenuAccessDto;
import com.leadSarv.entity.LsUserRoleMenuAccess;
import com.leadSarv.exception.ResourceNotFoundException;
import com.leadSarv.repository.LsUserRoleMenuAccessRepository;
import com.leadSarv.service.LsUserRoleMenuAccessService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LsUserRoleMenuAccessServiceImpl implements LsUserRoleMenuAccessService {

    private final LsUserRoleMenuAccessRepository repository;

    @Override
    public LsUserRoleMenuAccessDto create(LsUserRoleMenuAccessDto dto) {
        LsUserRoleMenuAccess entity = new LsUserRoleMenuAccess();
        entity.setRoleName(dto.getRoleName());
        entity.setMenuName(dto.getMenuName());
        entity.setMenuId(dto.getMenuId());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public LsUserRoleMenuAccessDto getById(Long id) {
        LsUserRoleMenuAccess entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Role Menu Access not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsUserRoleMenuAccessDto> getAll() {
        return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsUserRoleMenuAccessDto> getActive() {
        return repository.findByStatus(1).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LsUserRoleMenuAccessDto> getByRoleName(String roleName) {
        return repository.findByRoleName(roleName).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public LsUserRoleMenuAccessDto update(Long id, LsUserRoleMenuAccessDto dto) {
        LsUserRoleMenuAccess entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Role Menu Access not found with id: " + id));
        entity.setRoleName(dto.getRoleName());
        entity.setMenuName(dto.getMenuName());
        entity.setMenuId(dto.getMenuId());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity = repository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public void delete(Long id) {
        LsUserRoleMenuAccess entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Role Menu Access not found with id: " + id));
        entity.setStatus(0);
        repository.save(entity);
    }

    private LsUserRoleMenuAccessDto mapToDto(LsUserRoleMenuAccess entity) {
        LsUserRoleMenuAccessDto dto = new LsUserRoleMenuAccessDto();
        dto.setId(entity.getId());
        dto.setRoleName(entity.getRoleName());
        dto.setMenuName(entity.getMenuName());
        dto.setMenuId(entity.getMenuId());
        dto.setStatus(entity.getStatus());
        dto.setCreatedOn(entity.getCreatedOn());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedOn(entity.getUpdatedOn());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }
}
