package com.leadSarv.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsFinancialTaxDto extends BaseAuditDto {
    private String taxName;
    private BigDecimal taxPercentage;
}
