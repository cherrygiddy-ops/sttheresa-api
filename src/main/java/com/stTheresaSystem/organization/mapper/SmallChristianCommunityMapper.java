package com.stTheresaSystem.organization.mapper;

import com.stTheresaSystem.organization.dto.SmallChristianCommunityRequest;
import com.stTheresaSystem.organization.dto.SmallChristianCommunityResponse;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.entity.SubParish;

public class SmallChristianCommunityMapper {

    private SmallChristianCommunityMapper() {}

    public static SmallChristianCommunity toEntity(
        SmallChristianCommunityRequest request,
        SubParish subParish
    ) {
        SmallChristianCommunity entity = new SmallChristianCommunity();
        updateEntity(entity, request, subParish);
        return entity;
    }

    public static void updateEntity(
        SmallChristianCommunity entity,
        SmallChristianCommunityRequest request,
        SubParish subParish
    ) {
        entity.setName(request.name());
        entity.setSubParish(subParish);
    }

    public static SmallChristianCommunityResponse toResponse(
        SmallChristianCommunity entity
    ) {
        return new SmallChristianCommunityResponse(
            entity.getId(),
            entity.getName(),
            entity.getSubParish().getId(),
            entity.getSubParish().getName(),
            entity.isActive()
        );
    }
}
