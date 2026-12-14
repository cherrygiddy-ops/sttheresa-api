package com.stTheresaSystem.organization.mapper;

import com.stTheresaSystem.organization.dto.SubParishRequest;
import com.stTheresaSystem.organization.dto.SubParishResponse;
import com.stTheresaSystem.organization.entity.SubParish;

public class SubParishMapper {

    private SubParishMapper() {}

    public static SubParish toEntity(SubParishRequest request) {
        SubParish entity = new SubParish();
        entity.setName(request.name());
        return entity;
    }

    public static void updateEntity(
        SubParish entity,
        SubParishRequest request
    ) {
        entity.setName(request.name());
    }

    public static SubParishResponse toResponse(SubParish entity) {
        return new SubParishResponse(
            entity.getId(),
            entity.getName(),
            entity.isActive()
        );
    }
}
