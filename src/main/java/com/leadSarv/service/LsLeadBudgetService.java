package com.leadSarv.service;

import com.leadSarv.dto.LsLeadBudgetDto;

import java.util.List;

public interface LsLeadBudgetService {
    LsLeadBudgetDto create(LsLeadBudgetDto dto);
    LsLeadBudgetDto getById(Long id);
    List<LsLeadBudgetDto> getAll();
    List<LsLeadBudgetDto> getActive();
    LsLeadBudgetDto update(Long id, LsLeadBudgetDto dto);
    void delete(Long id);
}
