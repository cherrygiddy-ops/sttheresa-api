package com.stTheresaSystem.organization.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ParishRequest(
    @NotBlank @Size(max = 150) String name,
    @NotBlank @Size(max = 50) String code,
    String address,
    String phoneNumber,
    @Email String email,
    String diocese,
    String patronSaint,
    String description
) {}
