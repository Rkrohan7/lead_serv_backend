package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_project_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectStatus extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "project_status", nullable = false, length = 100)
    private String projectStatus;

    @Column(name = "description", length = 255)
    private String description;
}
