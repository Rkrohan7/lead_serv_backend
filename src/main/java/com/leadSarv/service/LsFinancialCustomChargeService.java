package com.leadSarv.service;

import com.leadSarv.dto.LsFinancialCustomChargeDto;

import java.util.List;

public interface LsFinancialCustomChargeService {
    LsFinancialCustomChargeDto create(LsFinancialCustomChargeDto dto);
    LsFinancialCustomChargeDto getById(Long id);
    List<LsFinancialCustomChargeDto> getAll();
    List<LsFinancialCustomChargeDto> getActive();
    LsFinancialCustomChargeDto update(Long id, LsFinancialCustomChargeDto dto);
    void delete(Long id);
}
