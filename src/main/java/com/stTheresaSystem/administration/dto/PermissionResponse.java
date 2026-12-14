package com.stTheresaSystem.administration.dto;

import java.util.UUID;

public record PermissionResponse(
    UUID id,
    String code,
    String name,
    String module,
    String description,
    boolean active
) {}
