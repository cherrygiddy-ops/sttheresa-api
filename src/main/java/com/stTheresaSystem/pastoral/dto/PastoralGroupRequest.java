package com.stTheresaSystem.pastoral.dto;

import com.stTheresaSystem.pastoral.enums.GroupType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public record PastoralGroupRequest(
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 50) String code,
    @NotNull GroupType groupType,
    @NotNull UUID parishId,
    UUID subParishId,
    UUID smallChristianCommunityId,
    String description,
    String meetingVenue
) {}
