package com.stTheresaSystem.administration.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record UserRoleRequest(
    @NotNull UUID userId,
    @NotNull UUID roleId,
    @NotNull LocalDate assignedDate,
    LocalDate expiryDate
) {}
