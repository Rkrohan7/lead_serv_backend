package com.leadSarv.service;

import com.leadSarv.dto.LsFinancialStandardChargeDto;

import java.util.List;

public interface LsFinancialStandardChargeService {
    LsFinancialStandardChargeDto create(LsFinancialStandardChargeDto dto);
    LsFinancialStandardChargeDto getById(Long id);
    List<LsFinancialStandardChargeDto> getAll();
    List<LsFinancialStandardChargeDto> getActive();
    LsFinancialStandardChargeDto update(Long id, LsFinancialStandardChargeDto dto);
    void delete(Long id);
}
