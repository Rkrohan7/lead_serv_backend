package com.leadSarv.service;

import com.leadSarv.dto.LsProjectStatusDto;

import java.util.List;

public interface LsProjectStatusService {
    LsProjectStatusDto create(LsProjectStatusDto dto);
    LsProjectStatusDto getById(Long id);
    List<LsProjectStatusDto> getAll();
    List<LsProjectStatusDto> getActive();
    LsProjectStatusDto update(Long id, LsProjectStatusDto dto);
    void delete(Long id);
}
