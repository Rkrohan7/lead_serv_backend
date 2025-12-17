package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadSourceNameDto extends BaseAuditDto {
    private String sourseName;
    private String sourseDetails;
}
