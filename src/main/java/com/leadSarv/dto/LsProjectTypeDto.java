package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectTypeDto extends BaseAuditDto {
    private String projectType;
    private String desc;
}
