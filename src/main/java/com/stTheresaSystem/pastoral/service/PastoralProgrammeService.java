package com.stTheresaSystem.pastoral.service;

import com.stTheresaSystem.pastoral.entity.PastoralProgramme;
import com.stTheresaSystem.pastoral.repository.PastoralProgrammeRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class PastoralProgrammeService extends AbstractCrudService<PastoralProgramme> {

    public PastoralProgrammeService(PastoralProgrammeRepository repository) {
        super(repository);
    }
}
