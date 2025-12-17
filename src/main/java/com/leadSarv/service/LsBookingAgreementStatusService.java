package com.leadSarv.service;

import com.leadSarv.dto.LsBookingAgreementStatusDto;

import java.util.List;

public interface LsBookingAgreementStatusService {
    LsBookingAgreementStatusDto create(LsBookingAgreementStatusDto dto);
    LsBookingAgreementStatusDto getById(Long id);
    List<LsBookingAgreementStatusDto> getAll();
    List<LsBookingAgreementStatusDto> getActive();
    LsBookingAgreementStatusDto update(Long id, LsBookingAgreementStatusDto dto);
    void delete(Long id);
}
