package com.stTheresaSystem.administration.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PermissionRequest(
    @NotBlank @Size(max = 100) String code,
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 100) String module,
    String description
) {}
