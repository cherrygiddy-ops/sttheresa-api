package com.stTheresaSystem.organization.mapper;

import com.stTheresaSystem.organization.dto.ParishRequest;
import com.stTheresaSystem.organization.dto.ParishResponse;
import com.stTheresaSystem.organization.entity.Parish;

public class ParishMapper {

    private ParishMapper() {
    }

    public static Parish toEntity(ParishRequest request) {
        Parish parish = new Parish();
        updateEntity(parish, request);
        return parish;
    }

    public static void updateEntity(Parish parish, ParishRequest request) {
        parish.setName(request.name());
        parish.setCode(request.code());
        parish.setAddress(request.address());
        parish.setPhoneNumber(request.phoneNumber());
        parish.setEmail(request.email());
        parish.setDiocese(request.diocese());
        parish.setPatronSaint(request.patronSaint());
        parish.setDescription(request.description());
    }

    public static ParishResponse toResponse(Parish parish) {
        return new ParishResponse(
            parish.getId(),
            parish.getName(),
            parish.getCode(),
            parish.getAddress(),
            parish.getPhoneNumber(),
            parish.getEmail(),
            parish.getDiocese(),
            parish.getPatronSaint(),
            parish.getDescription(),
            parish.isActive()
        );
    }
}
