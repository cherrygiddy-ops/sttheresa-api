package com.stTheresaSystem.sacrament.mapper;

import com.stTheresaSystem.sacrament.dto.SacramentCertificateRequest;
import com.stTheresaSystem.sacrament.dto.SacramentCertificateResponse;
import com.stTheresaSystem.sacrament.entity.SacramentCertificate;
import com.stTheresaSystem.sacrament.entity.SacramentType;

public class SacramentCertificateMapper {

    private SacramentCertificateMapper() {
    }

    public static SacramentCertificate toEntity(
        SacramentCertificateRequest request,
        SacramentType sacramentType
    ) {
        SacramentCertificate entity = new SacramentCertificate();
        updateEntity(entity, request, sacramentType);
        return entity;
    }

    public static void updateEntity(
        SacramentCertificate entity,
        SacramentCertificateRequest request,
        SacramentType sacramentType
    ) {
        entity.setSacramentType(sacramentType);
        entity.setRecordId(request.recordId());
        entity.setCertificateNumber(request.certificateNumber());
        entity.setIssueDate(request.issueDate());
        entity.setIssuedBy(request.issuedBy());
        entity.setRemarks(request.remarks());
    }

    public static SacramentCertificateResponse toResponse(
        SacramentCertificate entity
    ) {
        return new SacramentCertificateResponse(
            entity.getId(),
            entity.getSacramentType().getId(),
            entity.getSacramentType().getName(),
            entity.getRecordId(),
            entity.getCertificateNumber(),
            entity.getIssueDate(),
            entity.getIssuedBy(),
            entity.getRemarks()
        );
    }
}
