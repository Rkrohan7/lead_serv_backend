package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_user_role_menu_access")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsUserRoleMenuAccess extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "role_name", nullable = false, length = 100)
    private String roleName;

    @Column(name = "menu_name", length = 100)
    private String menuName;

    @Column(name = "menu_id")
    private Long menuId;
}
