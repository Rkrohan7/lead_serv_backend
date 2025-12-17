package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadCurrentLivingPlaceDto extends BaseAuditDto {
    private String leadCurrentLivingPlace;
    private String desc;
}
