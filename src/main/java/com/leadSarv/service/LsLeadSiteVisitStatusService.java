package com.leadSarv.service;

import com.leadSarv.dto.LsLeadSiteVisitStatusDto;

import java.util.List;

public interface LsLeadSiteVisitStatusService {
    LsLeadSiteVisitStatusDto create(LsLeadSiteVisitStatusDto dto);
    LsLeadSiteVisitStatusDto getById(Long id);
    List<LsLeadSiteVisitStatusDto> getAll();
    List<LsLeadSiteVisitStatusDto> getActive();
    LsLeadSiteVisitStatusDto update(Long id, LsLeadSiteVisitStatusDto dto);
    void delete(Long id);
}
