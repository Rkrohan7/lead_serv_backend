package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectStatusDto extends BaseAuditDto {
    private String projectStatus;
    private String desc;
}
