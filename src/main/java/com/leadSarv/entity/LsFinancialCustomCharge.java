package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "ls_financial_custom_charges")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsFinancialCustomCharge extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "custom_charges_name", nullable = false, length = 100)
    private String customChargesName;

    @Column(name = "calculate_based_on", length = 100)
    private String calculateBasedOn;

    @Column(name = "add_in_agree_grand_total")
    private Boolean addInAgreeGrandTotal;

    @Column(name = "tax_applicable")
    private Boolean taxApplicable;

    @Column(name = "tax_percentage", precision = 5, scale = 2)
    private BigDecimal taxPercentage;
}
