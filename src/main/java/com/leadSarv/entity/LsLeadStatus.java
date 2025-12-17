package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_lead_statuses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadStatus extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lead_statuse", nullable = false, length = 100)
    private String leadStatuse;

    @Column(name = "lead_desc", length = 255)
    private String leadDesc;
}
