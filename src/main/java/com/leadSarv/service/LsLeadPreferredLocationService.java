package com.leadSarv.service;

import com.leadSarv.dto.LsLeadPreferredLocationDto;

import java.util.List;

public interface LsLeadPreferredLocationService {
    LsLeadPreferredLocationDto create(LsLeadPreferredLocationDto dto);
    LsLeadPreferredLocationDto getById(Long id);
    List<LsLeadPreferredLocationDto> getAll();
    List<LsLeadPreferredLocationDto> getActive();
    LsLeadPreferredLocationDto update(Long id, LsLeadPreferredLocationDto dto);
    void delete(Long id);
}
