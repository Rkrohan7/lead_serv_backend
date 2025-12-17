package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadBudgetDto extends BaseAuditDto {
    private String leadBudget;
    private String desc;
}
