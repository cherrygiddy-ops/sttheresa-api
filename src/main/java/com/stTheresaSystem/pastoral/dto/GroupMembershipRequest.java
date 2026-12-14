package com.stTheresaSystem.pastoral.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record GroupMembershipRequest(
    @NotNull UUID pastoralGroupId,
    @NotNull UUID memberId,
    String position,
    @NotNull LocalDate joinedDate
) {}
