package com.stTheresaSystem.sacrament.service;

import com.stTheresaSystem.sacrament.entity.SacramentType;
import com.stTheresaSystem.sacrament.repository.SacramentTypeRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class SacramentTypeService extends AbstractCrudService<SacramentType> {

    public SacramentTypeService(SacramentTypeRepository repository) {
        super(repository);
    }
}
