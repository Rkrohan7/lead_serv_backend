package com.leadSarv.service;

import com.leadSarv.dto.LsProjectTypeDto;

import java.util.List;

public interface LsProjectTypeService {
    LsProjectTypeDto create(LsProjectTypeDto dto);
    LsProjectTypeDto getById(Long id);
    List<LsProjectTypeDto> getAll();
    List<LsProjectTypeDto> getActive();
    LsProjectTypeDto update(Long id, LsProjectTypeDto dto);
    void delete(Long id);
}
