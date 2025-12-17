package com.leadSarv.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsFinancialCustomChargeDto extends BaseAuditDto {
    private String customChargesName;
    private String calculateBasedOn;
    private Boolean addInAgreeGrandTotal;
    private Boolean taxApplicable;
    private BigDecimal taxPercentage;
}
