package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadTaskPriorityDto extends BaseAuditDto {
    private String taskPriority;
    private String taskPriorityDesc;
}
