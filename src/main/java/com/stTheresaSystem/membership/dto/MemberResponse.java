package com.stTheresaSystem.membership.dto;

import java.util.UUID;

public record MemberResponse(
    UUID id,
    String nationalId,
    String fullName,
    String phoneNumber,
    UUID subParishId,
    String subParishName,
    UUID smallChristianCommunityId,
    String smallChristianCommunityName
) {}
