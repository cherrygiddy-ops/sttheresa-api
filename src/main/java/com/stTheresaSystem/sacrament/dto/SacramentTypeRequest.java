package com.stTheresaSystem.sacrament.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SacramentTypeRequest(
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 50) String code,
    String description,
    boolean certificateRequired
) {}
