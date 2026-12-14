package com.stTheresaSystem.administration.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserSessionRequest(
    @NotNull UUID userId,
    @NotNull LocalDateTime expiresAt,
    String ipAddress
) {}
