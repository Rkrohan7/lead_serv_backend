package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_user_designations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsUserDesignation extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "designation_name", nullable = false, length = 100)
    private String designationName;

    @Column(name = "description", length = 255)
    private String description;
}
