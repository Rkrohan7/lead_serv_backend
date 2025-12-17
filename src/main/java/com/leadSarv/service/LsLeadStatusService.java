package com.leadSarv.service;

import com.leadSarv.dto.LsLeadStatusDto;

import java.util.List;

public interface LsLeadStatusService {
    LsLeadStatusDto create(LsLeadStatusDto dto);
    LsLeadStatusDto getById(Long id);
    List<LsLeadStatusDto> getAll();
    List<LsLeadStatusDto> getActive();
    LsLeadStatusDto update(Long id, LsLeadStatusDto dto);
    void delete(Long id);
}
