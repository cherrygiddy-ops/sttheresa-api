package com.stTheresaSystem.finance.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record BudgetLineResponse(
    UUID id,
    UUID budgetId,
    UUID fundId,
    String fundName,
    BigDecimal allocatedAmount,
    String description
) {}
