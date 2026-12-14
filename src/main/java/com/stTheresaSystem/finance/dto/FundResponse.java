package com.stTheresaSystem.finance.dto;

import java.util.UUID;

public record FundResponse(
    UUID id,
    String name,
    String code,
    UUID financialCategoryId,
    String financialCategoryName,
    boolean restricted,
    String description,
    boolean active
) {}
