package com.leadSarv.service;

import com.leadSarv.dto.LsUserRoleMenuAccessDto;

import java.util.List;

public interface LsUserRoleMenuAccessService {
    LsUserRoleMenuAccessDto create(LsUserRoleMenuAccessDto dto);
    LsUserRoleMenuAccessDto getById(Long id);
    List<LsUserRoleMenuAccessDto> getAll();
    List<LsUserRoleMenuAccessDto> getActive();
    List<LsUserRoleMenuAccessDto> getByRoleName(String roleName);
    LsUserRoleMenuAccessDto update(Long id, LsUserRoleMenuAccessDto dto);
    void delete(Long id);
}
