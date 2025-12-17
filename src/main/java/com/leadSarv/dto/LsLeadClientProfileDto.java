package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadClientProfileDto extends BaseAuditDto {
    private String leadClientProfile;
    private String desc;
}
