package com.stTheresaSystem.sacrament.repository;

import com.stTheresaSystem.sacrament.entity.SacramentCertificate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SacramentCertificateRepository extends JpaRepository<SacramentCertificate, UUID> {
}
