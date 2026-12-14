package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.BudgetStatus;
import java.time.LocalDate;
import java.util.UUID;

public record BudgetResponse(
    UUID id,
    String budgetCode,
    String name,
    LocalDate startDate,
    LocalDate endDate,
    BudgetStatus status,
    String description,
    boolean active
) {}
