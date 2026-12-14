package com.stTheresaSystem.sacrament.service;

import com.stTheresaSystem.sacrament.entity.SacramentCertificate;
import com.stTheresaSystem.sacrament.repository.SacramentCertificateRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class SacramentCertificateService extends AbstractCrudService<SacramentCertificate> {

    public SacramentCertificateService(SacramentCertificateRepository repository) {
        super(repository);
    }
}
