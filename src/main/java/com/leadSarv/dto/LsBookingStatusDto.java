package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsBookingStatusDto extends BaseAuditDto {
    private String bookingStatus;
    private String desc;
}
