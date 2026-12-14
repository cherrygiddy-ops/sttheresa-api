package com.stTheresaSystem.administration.dto;

import com.stTheresaSystem.administration.enums.AuditAction;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record AuditLogRequest(
    @NotNull AuditAction action,
    @NotNull String entityName,
    UUID entityId,
    String description
) {}
