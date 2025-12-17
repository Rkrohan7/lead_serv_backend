package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectUnitTypeDto extends BaseAuditDto {
    private String unitType;
    private String desc;
}
