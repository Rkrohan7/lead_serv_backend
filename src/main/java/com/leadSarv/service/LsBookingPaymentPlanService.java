package com.leadSarv.service;

import com.leadSarv.dto.LsBookingPaymentPlanDto;

import java.util.List;

public interface LsBookingPaymentPlanService {
    LsBookingPaymentPlanDto create(LsBookingPaymentPlanDto dto);
    LsBookingPaymentPlanDto getById(Long id);
    List<LsBookingPaymentPlanDto> getAll();
    List<LsBookingPaymentPlanDto> getActive();
    LsBookingPaymentPlanDto update(Long id, LsBookingPaymentPlanDto dto);
    void delete(Long id);
}
