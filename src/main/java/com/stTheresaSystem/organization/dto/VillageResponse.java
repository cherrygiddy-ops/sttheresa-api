package com.stTheresaSystem.organization.dto;

import java.util.UUID;

public record VillageResponse(
    UUID id,
    String name,
    String code,
    UUID sccId,
    String sccName,
    String location,
    String description,
    boolean active
) {}
