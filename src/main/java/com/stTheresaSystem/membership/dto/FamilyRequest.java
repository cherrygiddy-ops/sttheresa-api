package com.stTheresaSystem.membership.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record FamilyRequest(
    @NotBlank @Size(max = 50) String familyNumber,
    @NotBlank @Size(max = 150) String familyName,
    @NotNull UUID villageId,
    String address,
    String phoneNumber,
    String notes,
    UUID householdHeadId
) {}
