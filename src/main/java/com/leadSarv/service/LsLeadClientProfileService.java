package com.leadSarv.service;

import com.leadSarv.dto.LsLeadClientProfileDto;

import java.util.List;

public interface LsLeadClientProfileService {
    LsLeadClientProfileDto create(LsLeadClientProfileDto dto);
    LsLeadClientProfileDto getById(Long id);
    List<LsLeadClientProfileDto> getAll();
    List<LsLeadClientProfileDto> getActive();
    LsLeadClientProfileDto update(Long id, LsLeadClientProfileDto dto);
    void delete(Long id);
}
