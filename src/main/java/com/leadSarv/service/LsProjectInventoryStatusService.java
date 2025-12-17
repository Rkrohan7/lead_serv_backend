package com.leadSarv.service;

import com.leadSarv.dto.LsProjectInventoryStatusDto;

import java.util.List;

public interface LsProjectInventoryStatusService {
    LsProjectInventoryStatusDto create(LsProjectInventoryStatusDto dto);
    LsProjectInventoryStatusDto getById(Long id);
    List<LsProjectInventoryStatusDto> getAll();
    List<LsProjectInventoryStatusDto> getActive();
    LsProjectInventoryStatusDto update(Long id, LsProjectInventoryStatusDto dto);
    void delete(Long id);
}
