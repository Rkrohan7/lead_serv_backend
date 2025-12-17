package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_project_unit_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectUnitType extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "unit_type", nullable = false, length = 100)
    private String unitType;

    @Column(name = "description", length = 255)
    private String description;
}
