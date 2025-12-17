package com.leadSarv.service;

import com.leadSarv.dto.LsConditionalStampDutyRuleDto;

import java.util.List;

public interface LsConditionalStampDutyRuleService {
    LsConditionalStampDutyRuleDto create(LsConditionalStampDutyRuleDto dto);
    LsConditionalStampDutyRuleDto getById(Long id);
    List<LsConditionalStampDutyRuleDto> getAll();
    List<LsConditionalStampDutyRuleDto> getActive();
    LsConditionalStampDutyRuleDto update(Long id, LsConditionalStampDutyRuleDto dto);
    void delete(Long id);
}
