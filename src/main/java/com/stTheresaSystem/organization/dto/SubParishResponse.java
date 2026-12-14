package com.stTheresaSystem.organization.dto;

import java.util.UUID;

public record SubParishResponse(
    UUID id,
    String name,
    boolean active
) {}
