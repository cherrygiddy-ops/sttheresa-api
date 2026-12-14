package com.stTheresaSystem.membership.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record MemberRequest(
    @NotBlank @Size(max = 50) String nationalId,
    @NotBlank @Size(max = 200) String fullName,
    @NotBlank @Size(max = 30) String phoneNumber,
    @NotNull UUID subParishId,
    @NotNull UUID smallChristianCommunityId
) {}
