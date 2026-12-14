package com.stTheresaSystem.organization.service;

import com.stTheresaSystem.organization.entity.Village;
import com.stTheresaSystem.organization.repository.VillageRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class VillageService extends AbstractCrudService<Village> {

    public VillageService(VillageRepository repository) {
        super(repository);
    }
}
