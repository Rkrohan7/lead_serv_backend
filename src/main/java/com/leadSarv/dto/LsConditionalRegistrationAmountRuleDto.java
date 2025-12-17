package com.leadSarv.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsConditionalRegistrationAmountRuleDto extends BaseAuditDto {
    private String considerationComparisinSign;
    private BigDecimal considerationValue;
    private String calculationMethod;
    private BigDecimal percentageValue;
}
