package com.stTheresaSystem.sacrament.dto;

import java.time.LocalDate;
import java.util.UUID;

public record SacramentCertificateResponse(
    UUID id,
    UUID sacramentTypeId,
    String sacramentTypeName,
    UUID recordId,
    String certificateNumber,
    LocalDate issueDate,
    String issuedBy,
    String remarks
) {}
