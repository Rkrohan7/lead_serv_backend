package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_booking_possession_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsBookingPossessionStatus extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "possession_status", nullable = false, length = 100)
    private String possessionStatus;

    @Column(name = "description", length = 255)
    private String description;
}
