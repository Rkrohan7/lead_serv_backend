package com.leadSarv.service;

import com.leadSarv.dto.LsUserDesignationDto;

import java.util.List;

public interface LsUserDesignationService {
    LsUserDesignationDto create(LsUserDesignationDto dto);
    LsUserDesignationDto getById(Long id);
    List<LsUserDesignationDto> getAll();
    List<LsUserDesignationDto> getActive();
    LsUserDesignationDto update(Long id, LsUserDesignationDto dto);
    void delete(Long id);
}
