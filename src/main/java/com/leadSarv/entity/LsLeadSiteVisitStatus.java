package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_lead_site_visit_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadSiteVisitStatus extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "site_visit_status", nullable = false, length = 100)
    private String siteVisitStatus;

    @Column(name = "site_visit_status_desc", length = 255)
    private String siteVisitStatusDesc;
}
