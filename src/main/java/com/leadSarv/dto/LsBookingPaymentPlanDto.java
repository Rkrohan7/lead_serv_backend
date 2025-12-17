package com.leadSarv.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsBookingPaymentPlanDto extends BaseAuditDto {
    private String milestoneName;
    private BigDecimal percentage;
    private LocalDate completionDate;
}
