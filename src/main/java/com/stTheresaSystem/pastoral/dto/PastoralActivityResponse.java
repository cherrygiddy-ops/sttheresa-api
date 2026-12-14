package com.stTheresaSystem.pastoral.dto;

import com.stTheresaSystem.pastoral.enums.ActivityStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record PastoralActivityResponse(
    UUID id,
    String title,
    UUID parishId,
    String parishName,
    UUID pastoralGroupId,
    String pastoralGroupName,
    LocalDateTime startDateTime,
    LocalDateTime endDateTime,
    String venue,
    String description,
    ActivityStatus status,
    Integer expectedAttendance,
    Integer actualAttendance
) {}
