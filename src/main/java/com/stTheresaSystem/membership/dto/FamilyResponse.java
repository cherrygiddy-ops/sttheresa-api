package com.stTheresaSystem.membership.dto;

import java.util.UUID;

public record FamilyResponse(
    UUID id,
    String familyNumber,
    String familyName,
    UUID villageId,
    String villageName,
    String address,
    String phoneNumber,
    String notes,
    UUID householdHeadId,
    String householdHeadName,
    boolean active
) {}
