package com.stTheresaSystem.finance.dto;

import com.stTheresaSystem.finance.enums.RemittanceStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record RemittanceResponse(
    UUID id,
    UUID subParishId,
    String subParishName,
    UUID smallChristianCommunityId,
    String smallChristianCommunityName,
    LocalDate remittanceDate,
    BigDecimal declaredAmount,
    BigDecimal receivedAmount,
    RemittanceStatus status,
    UUID receivedBy,
    String description
) {}
