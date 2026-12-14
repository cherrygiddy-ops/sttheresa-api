package com.stTheresaSystem.sacrament.dto;

import java.util.UUID;

public record SacramentTypeResponse(
    UUID id,
    String name,
    String code,
    String description,
    boolean certificateRequired,
    boolean active
) {}
