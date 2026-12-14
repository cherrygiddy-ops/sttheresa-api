package com.stTheresaSystem.pastoral.dto;

import com.stTheresaSystem.pastoral.enums.GroupType;
import java.util.UUID;

public record PastoralGroupResponse(
    UUID id,
    String name,
    String code,
    GroupType groupType,
    UUID parishId,
    String parishName,
    UUID subParishId,
    String subParishName,
    UUID smallChristianCommunityId,
    String smallChristianCommunityName,
    String description,
    String meetingVenue,
    boolean active
) {}
