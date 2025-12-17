package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsUserDesignationDto extends BaseAuditDto {
    private String designationName;
    private String desc;
}
