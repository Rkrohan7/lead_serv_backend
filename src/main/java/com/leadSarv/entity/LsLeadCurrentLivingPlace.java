package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_lead_current_living_place")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadCurrentLivingPlace extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lead_current_living_place", nullable = false, length = 100)
    private String leadCurrentLivingPlace;

    @Column(name = "description", length = 255)
    private String description;
}
