package com.stTheresaSystem.finance.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public record CollectionEntryRequest(
    @NotNull UUID parishCollectionId,
    UUID memberId,
    UUID familyId,
    @NotNull @DecimalMin("0.01") BigDecimal amount,
    String description
) {}
