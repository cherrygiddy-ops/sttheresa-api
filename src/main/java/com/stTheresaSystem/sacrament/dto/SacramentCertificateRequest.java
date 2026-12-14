package com.stTheresaSystem.sacrament.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record SacramentCertificateRequest(
    @NotNull UUID sacramentTypeId,
    @NotNull UUID recordId,
    @NotBlank String certificateNumber,
    @NotNull LocalDate issueDate,
    String issuedBy,
    String remarks
) {}
