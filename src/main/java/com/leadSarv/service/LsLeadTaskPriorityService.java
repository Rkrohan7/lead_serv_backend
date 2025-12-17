package com.leadSarv.service;

import com.leadSarv.dto.LsLeadTaskPriorityDto;

import java.util.List;

public interface LsLeadTaskPriorityService {
    LsLeadTaskPriorityDto create(LsLeadTaskPriorityDto dto);
    LsLeadTaskPriorityDto getById(Long id);
    List<LsLeadTaskPriorityDto> getAll();
    List<LsLeadTaskPriorityDto> getActive();
    LsLeadTaskPriorityDto update(Long id, LsLeadTaskPriorityDto dto);
    void delete(Long id);
}
