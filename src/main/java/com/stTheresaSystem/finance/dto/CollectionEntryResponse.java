package com.stTheresaSystem.finance.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record CollectionEntryResponse(
    UUID id,
    UUID parishCollectionId,
    UUID memberId,
    String memberName,
    UUID familyId,
    String familyName,
    BigDecimal amount,
    String description
) {}
