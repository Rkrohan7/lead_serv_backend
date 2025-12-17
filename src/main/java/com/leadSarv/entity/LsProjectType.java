package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_project_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectType extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "project_type", nullable = false, length = 100)
    private String projectType;

    @Column(name = "description", length = 255)
    private String desc;
}
