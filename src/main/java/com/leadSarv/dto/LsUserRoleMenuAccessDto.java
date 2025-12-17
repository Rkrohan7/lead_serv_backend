package com.leadSarv.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsUserRoleMenuAccessDto extends BaseAuditDto {
    private String roleName;
    private String menuName;
    private Long menuId;
}
