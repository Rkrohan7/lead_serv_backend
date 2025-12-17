package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "ls_conditional_registration_amount_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsConditionalRegistrationAmountRule extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "consideration_comparisin_sign", length = 10)
    private String considerationComparisinSign;

    @Column(name = "consideration_value", precision = 15, scale = 2)
    private BigDecimal considerationValue;

    @Column(name = "calculation_method", length = 50)
    private String calculationMethod;

    @Column(name = "percentage_value", precision = 5, scale = 2)
    private BigDecimal percentageValue;
}
