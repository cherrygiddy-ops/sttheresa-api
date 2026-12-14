package com.stTheresaSystem.organization.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record VillageRequest(
    @NotBlank @Size(max = 150) String name,
    @NotBlank @Size(max = 50) String code,
    @NotNull UUID sccId,
    String location,
    String description
) {}
