package com.stTheresaSystem.organization.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SubParishRequest(
    @NotBlank @Size(max = 150) String name
) {}
