package com.stTheresaSystem.organization.dto;

import java.util.UUID;

public record SmallChristianCommunityResponse(
    UUID id,
    String name,
    UUID subParishId,
    String subParishName,
    boolean active
) {}
