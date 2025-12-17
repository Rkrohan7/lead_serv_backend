package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsBookingAgreementStatusDto extends BaseAuditDto {
    private String bookingAgreementStatus;
    private String desc;
}
