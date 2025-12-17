package com.leadSarv.service;

import com.leadSarv.dto.LsLeadCurrentLivingPlaceDto;

import java.util.List;

public interface LsLeadCurrentLivingPlaceService {
    LsLeadCurrentLivingPlaceDto create(LsLeadCurrentLivingPlaceDto dto);
    LsLeadCurrentLivingPlaceDto getById(Long id);
    List<LsLeadCurrentLivingPlaceDto> getAll();
    List<LsLeadCurrentLivingPlaceDto> getActive();
    LsLeadCurrentLivingPlaceDto update(Long id, LsLeadCurrentLivingPlaceDto dto);
    void delete(Long id);
}
