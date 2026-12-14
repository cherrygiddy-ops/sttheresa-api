package com.stTheresaSystem.pastoral.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDateTime;
import java.util.UUID;

public record PastoralEventRequest(
    @NotBlank String title,
    @NotNull UUID parishId,
    @NotNull LocalDateTime startDateTime,
    @NotNull LocalDateTime endDateTime,
    String venue,
    String description,
    @PositiveOrZero Integer expectedAttendance
) {}
