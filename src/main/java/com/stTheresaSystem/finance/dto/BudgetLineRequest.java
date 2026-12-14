package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public record BudgetLineRequest(
    @NotNull UUID budgetId,
    @NotNull UUID fundId,
    @NotNull @DecimalMin("0.01") BigDecimal allocatedAmount,
    String description
) {}
