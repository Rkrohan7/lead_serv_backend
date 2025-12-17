package com.leadSarv.service;

import com.leadSarv.dto.LsConditionalRegistrationAmountRuleDto;

import java.util.List;

public interface LsConditionalRegistrationAmountRuleService {
    LsConditionalRegistrationAmountRuleDto create(LsConditionalRegistrationAmountRuleDto dto);
    LsConditionalRegistrationAmountRuleDto getById(Long id);
    List<LsConditionalRegistrationAmountRuleDto> getAll();
    List<LsConditionalRegistrationAmountRuleDto> getActive();
    LsConditionalRegistrationAmountRuleDto update(Long id, LsConditionalRegistrationAmountRuleDto dto);
    void delete(Long id);
}
