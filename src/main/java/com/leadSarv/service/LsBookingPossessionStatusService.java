package com.leadSarv.service;

import com.leadSarv.dto.LsBookingPossessionStatusDto;

import java.util.List;

public interface LsBookingPossessionStatusService {
    LsBookingPossessionStatusDto create(LsBookingPossessionStatusDto dto);
    LsBookingPossessionStatusDto getById(Long id);
    List<LsBookingPossessionStatusDto> getAll();
    List<LsBookingPossessionStatusDto> getActive();
    LsBookingPossessionStatusDto update(Long id, LsBookingPossessionStatusDto dto);
    void delete(Long id);
}
