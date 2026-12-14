package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "remittance_entries")
public class RemittanceEntry extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "remittance_id", nullable = false)
    private Remittance remittance;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fund_id", nullable = false)
    private Fund fund;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal declaredAmount;

    @Column(precision = 14, scale = 2)
    private BigDecimal receivedAmount = BigDecimal.ZERO;
}
