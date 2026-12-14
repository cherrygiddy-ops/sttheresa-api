package com.stTheresaSystem.administration.dto;

import java.util.UUID;

public record RoleResponse(
    UUID id,
    String name,
    String code,
    String description,
    boolean systemRole,
    boolean active
) {}
