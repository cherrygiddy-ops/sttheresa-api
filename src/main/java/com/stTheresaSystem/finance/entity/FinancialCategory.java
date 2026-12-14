package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.finance.enums.FinancialCategoryType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "financial_categories")
public class FinancialCategory extends StatusEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private FinancialCategoryType type;

    @Column(precision = 5, scale = 2)
    private BigDecimal percentage;

    @Column(length = 255)
    private String description;
}
