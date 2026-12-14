package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.finance.enums.RemittanceStatus;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.entity.SubParish;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "remittances")
public class Remittance extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_parish_id")
    private SubParish subParish;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scc_id")
    private SmallChristianCommunity smallChristianCommunity;

    @Column(nullable = false)
    private LocalDate remittanceDate;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal declaredAmount;

    @Column(precision = 14, scale = 2)
    private BigDecimal receivedAmount = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private RemittanceStatus status = RemittanceStatus.DRAFT;

    @Column(length = 100)
    private String receivedBy;

    @Column(length = 500)
    private String description;
}
