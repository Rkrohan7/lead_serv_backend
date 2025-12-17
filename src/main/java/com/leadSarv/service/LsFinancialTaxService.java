package com.leadSarv.service;

import com.leadSarv.dto.LsFinancialTaxDto;

import java.util.List;

public interface LsFinancialTaxService {
    LsFinancialTaxDto create(LsFinancialTaxDto dto);
    LsFinancialTaxDto getById(Long id);
    List<LsFinancialTaxDto> getAll();
    List<LsFinancialTaxDto> getActive();
    LsFinancialTaxDto update(Long id, LsFinancialTaxDto dto);
    void delete(Long id);
}
