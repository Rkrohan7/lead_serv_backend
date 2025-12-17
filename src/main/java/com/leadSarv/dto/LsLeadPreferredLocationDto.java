package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadPreferredLocationDto extends BaseAuditDto {
    private String leadPreferredLocation;
    private String desc;
}
