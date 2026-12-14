package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.finance.enums.CollectionType;
import com.stTheresaSystem.organization.entity.Parish;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "parish_collections")
public class ParishCollection extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CollectionType collectionType;

    @Column(nullable = false)
    private LocalDate collectionDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fund_id", nullable = false)
    private Fund fund;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private FinancialAccount account;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal totalAmount;

    @Column(length = 500)
    private String description;
}
