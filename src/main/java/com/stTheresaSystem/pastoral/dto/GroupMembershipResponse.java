package com.stTheresaSystem.pastoral.dto;

import java.time.LocalDate;
import java.util.UUID;

public record GroupMembershipResponse(
    UUID id,
    UUID pastoralGroupId,
    String pastoralGroupName,
    UUID memberId,
    String memberName,
    String position,
    LocalDate joinedDate,
    LocalDate leftDate,
    boolean active
) {}
