package com.leadSarv.service;

import com.leadSarv.dto.LsLeadChannelSourceDto;

import java.util.List;

public interface LsLeadChannelSourceService {
    LsLeadChannelSourceDto create(LsLeadChannelSourceDto dto);
    LsLeadChannelSourceDto getById(Long id);
    List<LsLeadChannelSourceDto> getAll();
    List<LsLeadChannelSourceDto> getActive();
    LsLeadChannelSourceDto update(Long id, LsLeadChannelSourceDto dto);
    void delete(Long id);
}
