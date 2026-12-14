package com.stTheresaSystem.organization.mapper;

import com.stTheresaSystem.organization.dto.VillageRequest;
import com.stTheresaSystem.organization.dto.VillageResponse;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.entity.Village;

public class VillageMapper {

    private VillageMapper() {
    }

    public static Village toEntity(
        VillageRequest request,
        SmallChristianCommunity scc
    ) {
        Village entity = new Village();
        updateEntity(entity, request, scc);
        return entity;
    }

    public static void updateEntity(
        Village entity,
        VillageRequest request,
        SmallChristianCommunity scc
    ) {
        entity.setName(request.name());
        entity.setCode(request.code());
        entity.setSmallChristianCommunity(scc);
        entity.setLocation(request.location());
        entity.setDescription(request.description());
    }

    public static VillageResponse toResponse(Village entity) {
        return new VillageResponse(
            entity.getId(),
            entity.getName(),
            entity.getCode(),
            entity.getSmallChristianCommunity().getId(),
            entity.getSmallChristianCommunity().getName(),
            entity.getLocation(),
            entity.getDescription(),
            entity.isActive()
        );
    }
}
