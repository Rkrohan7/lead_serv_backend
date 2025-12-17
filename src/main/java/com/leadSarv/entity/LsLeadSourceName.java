package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_lead_sourse_name")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadSourceName extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sourse_name", nullable = false, length = 100)
    private String sourseName;

    @Column(name = "sourse_details", length = 255)
    private String sourseDetails;
}
