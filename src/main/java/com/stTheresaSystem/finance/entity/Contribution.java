package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.finance.enums.ContributionStatus;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.entity.Member;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "contributions")
public class Contribution extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id")
    private Family family;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private FinancialCategory category;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fund_id", nullable = false)
    private Fund fund;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "financial_period_id")
    private FinancialPeriod financialPeriod;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal expectedAmount;

    @Column(nullable = false)
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ContributionStatus status = ContributionStatus.PENDING;

    @Column(length = 500)
    private String description;
}
