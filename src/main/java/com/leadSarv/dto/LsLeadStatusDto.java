package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadStatusDto extends BaseAuditDto {
    private String leadStatuse;
    private String leadDesc;
}
