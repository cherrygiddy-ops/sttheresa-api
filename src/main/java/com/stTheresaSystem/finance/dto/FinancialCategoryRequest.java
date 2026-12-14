package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.FinancialCategoryType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record FinancialCategoryRequest(
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 50) String code,
    @NotNull FinancialCategoryType categoryType,
    @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal percentage,
    String description
) {}
