package com.stTheresaSystem.administration.dto;

import java.time.LocalDate;
import java.util.UUID;

public record UserRoleResponse(
    UUID id,
    UUID userId,
    String username,
    UUID roleId,
    String roleName,
    LocalDate assignedDate,
    LocalDate expiryDate,
    UUID assignedBy
) {}
