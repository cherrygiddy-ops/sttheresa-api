package com.stTheresaSystem.finance.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record RemittanceEntryResponse(
    UUID id,
    UUID remittanceId,
    UUID fundId,
    String fundName,
    BigDecimal declaredAmount,
    BigDecimal receivedAmount
) {}
