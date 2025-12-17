package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsBookingPossessionStatusDto extends BaseAuditDto {
    private String possessionStatus;
    private String desc;
}
