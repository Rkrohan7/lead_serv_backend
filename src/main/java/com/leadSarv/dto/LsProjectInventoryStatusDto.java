package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectInventoryStatusDto extends BaseAuditDto {
    private String inventoryStatus;
    private String desc;
}
