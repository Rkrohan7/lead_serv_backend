package com.leadSarv.service;

import com.leadSarv.dto.LsBookingStatusDto;

import java.util.List;

public interface LsBookingStatusService {
    LsBookingStatusDto create(LsBookingStatusDto dto);
    LsBookingStatusDto getById(Long id);
    List<LsBookingStatusDto> getAll();
    List<LsBookingStatusDto> getActive();
    LsBookingStatusDto update(Long id, LsBookingStatusDto dto);
    void delete(Long id);
}
