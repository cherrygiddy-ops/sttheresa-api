package com.stTheresaSystem.pastoral.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record PastoralEventResponse(
    UUID id,
    String title,
    UUID parishId,
    String parishName,
    LocalDateTime startDateTime,
    LocalDateTime endDateTime,
    String venue,
    String description,
    boolean cancelled,
    Integer expectedAttendance
) {}
