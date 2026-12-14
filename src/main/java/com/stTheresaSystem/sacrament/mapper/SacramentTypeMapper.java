package com.stTheresaSystem.sacrament.mapper;

import com.stTheresaSystem.sacrament.dto.SacramentTypeRequest;
import com.stTheresaSystem.sacrament.dto.SacramentTypeResponse;
import com.stTheresaSystem.sacrament.entity.SacramentType;

public class SacramentTypeMapper {

    private SacramentTypeMapper() {
    }

    public static SacramentType toEntity(SacramentTypeRequest request) {
        SacramentType entity = new SacramentType();
        updateEntity(entity, request);
        return entity;
    }

    public static void updateEntity(
        SacramentType entity,
        SacramentTypeRequest request
    ) {
        entity.setName(request.name());
        entity.setCode(request.code());
        entity.setDescription(request.description());
        entity.setCertificateRequired(request.certificateRequired());
    }

    public static SacramentTypeResponse toResponse(SacramentType entity) {
        return new SacramentTypeResponse(
            entity.getId(),
            entity.getName(),
            entity.getCode(),
            entity.getDescription(),
            entity.isCertificateRequired(),
            entity.isActive()
        );
    }
}
