package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_lead_client_profile")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadClientProfile extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lead_client_profile", nullable = false, length = 100)
    private String leadClientProfile;

    @Column(name = "description", length = 255)
    private String description;
}
