package com.leadSarv.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsFinancialStandardChargeDto extends BaseAuditDto {
    private String standardChargesName;
    private String calculateBasedOn;
    private Boolean taxApplicable;
    private Integer monthApplicable;
    private BigDecimal taxPercentage;
}
