package com.stTheresaSystem.administration.dto;

import com.stTheresaSystem.administration.enums.AuditAction;
import java.time.LocalDateTime;
import java.util.UUID;

public record AuditLogResponse(
    UUID id,
    UUID userId,
    String username,
    AuditAction action,
    String entityName,
    UUID entityId,
    String description,
    String ipAddress,
    String userAgent,
    LocalDateTime createdAt
) {}
