package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ExpenseRequest(
    @NotBlank String title,
    @NotNull @DecimalMin("0.01") BigDecimal amount,
    @NotNull UUID fundId,
    @NotNull UUID financialAccountId,
    @NotNull LocalDate expenseDate,
    String description
) {}
