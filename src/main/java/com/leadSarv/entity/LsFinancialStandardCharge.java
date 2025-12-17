package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "ls_financial_standard_charges")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsFinancialStandardCharge extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "standard_charges_name", nullable = false, length = 100)
    private String standardChargesName;

    @Column(name = "calculate_based_on", length = 100)
    private String calculateBasedOn;

    @Column(name = "tax_applicable")
    private Boolean taxApplicable;

    @Column(name = "month_applicable")
    private Integer monthApplicable;

    @Column(name = "tax_percentage", precision = 5, scale = 2)
    private BigDecimal taxPercentage;
}
