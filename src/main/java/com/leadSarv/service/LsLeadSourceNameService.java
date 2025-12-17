package com.leadSarv.service;

import com.leadSarv.dto.LsLeadSourceNameDto;

import java.util.List;

public interface LsLeadSourceNameService {
    LsLeadSourceNameDto create(LsLeadSourceNameDto dto);
    LsLeadSourceNameDto getById(Long id);
    List<LsLeadSourceNameDto> getAll();
    List<LsLeadSourceNameDto> getActive();
    LsLeadSourceNameDto update(Long id, LsLeadSourceNameDto dto);
    void delete(Long id);
}
