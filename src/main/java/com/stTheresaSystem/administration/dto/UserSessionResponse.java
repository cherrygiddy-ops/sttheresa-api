package com.stTheresaSystem.administration.dto;

import com.stTheresaSystem.administration.enums.SessionStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserSessionResponse(
    UUID id,
    UUID userId,
    String username,
    LocalDateTime issuedAt,
    LocalDateTime expiresAt,
    LocalDateTime revokedAt,
    SessionStatus status,
    String ipAddress
) {}
