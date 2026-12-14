package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.FinancialCategoryType;
import java.math.BigDecimal;
import java.util.UUID;

public record FinancialCategoryResponse(
    UUID id,
    String name,
    String code,
    FinancialCategoryType categoryType,
    BigDecimal percentage,
    String description,
    boolean active
) {}
