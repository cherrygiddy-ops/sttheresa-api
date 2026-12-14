package com.stTheresaSystem.membership.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record FamilyMemberRequest(
    @NotNull UUID familyId,
    @NotNull UUID memberId,
    @NotBlank String relationship,
    @NotNull LocalDate joinedDate,
    LocalDate leftDate,
    boolean current
) {}
