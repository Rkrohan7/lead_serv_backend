package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadSiteVisitStatusDto extends BaseAuditDto {
    private String siteVisitStatus;
    private String siteVisitStatusDesc;
}
