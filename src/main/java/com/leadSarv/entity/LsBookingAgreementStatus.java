package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_booking_agreement_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsBookingAgreementStatus extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "booking_agreement_status", nullable = false, length = 100)
    private String bookingAgreementStatus;

    @Column(name = "description", length = 255)
    private String description;
}
