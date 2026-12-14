package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.CollectionType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ParishCollectionRequest(
    @NotNull UUID parishId,
    @NotNull CollectionType collectionType,
    @NotNull LocalDate collectionDate,
    @NotNull UUID fundId,
    @NotNull UUID financialAccountId,
    @NotNull @DecimalMin("0.00") BigDecimal totalAmount,
    String description
) {}
