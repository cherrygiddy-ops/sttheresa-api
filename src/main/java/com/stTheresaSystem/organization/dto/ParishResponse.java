package com.stTheresaSystem.organization.dto;

import java.util.UUID;

public record ParishResponse(
    UUID id,
    String name,
    String code,
    String address,
    String phoneNumber,
    String email,
    String diocese,
    String patronSaint,
    String description,
    boolean active
) {}
