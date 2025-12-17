package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_project_inventory_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsProjectInventoryStatus extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "inventory_status", nullable = false, length = 100)
    private String inventoryStatus;

    @Column(name = "description", length = 255)
    private String description;
}
