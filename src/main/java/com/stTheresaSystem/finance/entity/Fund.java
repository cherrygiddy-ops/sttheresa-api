package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "funds")
public class Fund extends StatusEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "financial_category_id", nullable = false)
    private FinancialCategory financialCategory;

    @Column(nullable = false)
    private boolean restricted = false;

    @Column(length = 500)
    private String description;
}
