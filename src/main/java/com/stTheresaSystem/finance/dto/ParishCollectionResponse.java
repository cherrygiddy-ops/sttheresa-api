package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.CollectionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ParishCollectionResponse(
    UUID id,
    UUID parishId,
    String parishName,
    CollectionType collectionType,
    LocalDate collectionDate,
    UUID fundId,
    String fundName,
    UUID financialAccountId,
    String financialAccountName,
    BigDecimal totalAmount,
    String description
) {}
