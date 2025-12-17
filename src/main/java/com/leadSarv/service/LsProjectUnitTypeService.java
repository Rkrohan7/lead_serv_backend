package com.leadSarv.service;

import com.leadSarv.dto.LsProjectUnitTypeDto;

import java.util.List;

public interface LsProjectUnitTypeService {
    LsProjectUnitTypeDto create(LsProjectUnitTypeDto dto);
    LsProjectUnitTypeDto getById(Long id);
    List<LsProjectUnitTypeDto> getAll();
    List<LsProjectUnitTypeDto> getActive();
    LsProjectUnitTypeDto update(Long id, LsProjectUnitTypeDto dto);
    void delete(Long id);
}
