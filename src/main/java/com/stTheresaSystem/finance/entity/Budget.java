package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.finance.enums.BudgetStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "budgets")
public class Budget extends StatusEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String budgetCode;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private BudgetStatus status = BudgetStatus.DRAFT;

    @Column(length = 500)
    private String description;
}
