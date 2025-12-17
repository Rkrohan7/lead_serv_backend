package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_booking_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsBookingStatus extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "booking_status", nullable = false, length = 100)
    private String bookingStatus;

    @Column(name = "description", length = 255)
    private String description;
}
