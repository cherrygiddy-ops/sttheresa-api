package com.stTheresaSystem.membership.dto;

import java.time.LocalDate;
import java.util.UUID;

public record FamilyMemberResponse(
    UUID id,
    UUID familyId,
    String familyName,
    UUID memberId,
    String memberName,
    String relationship,
    LocalDate joinedDate,
    LocalDate leftDate,
    boolean current
) {}
