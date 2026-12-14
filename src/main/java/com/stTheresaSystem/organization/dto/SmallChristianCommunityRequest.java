package com.stTheresaSystem.organization.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record SmallChristianCommunityRequest(
    @NotBlank @Size(max = 150) String name,
    @NotNull UUID subParishId
) {}
