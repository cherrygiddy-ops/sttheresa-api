package com.stTheresaSystem.administration.dto;

import com.stTheresaSystem.administration.enums.UserStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record SystemUserResponse(
    UUID id,
    String username,
    String email,
    String firstName,
    String lastName,
    String phoneNumber,
    UserStatus status,
    boolean accountNonLocked,
    LocalDateTime lastLoginAt,
    LocalDateTime passwordChangedAt
) {}
