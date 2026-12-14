package com.stTheresaSystem.pastoral.service;

import com.stTheresaSystem.pastoral.entity.PastoralActivity;
import com.stTheresaSystem.pastoral.repository.PastoralActivityRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class PastoralActivityService extends AbstractCrudService<PastoralActivity> {

    public PastoralActivityService(PastoralActivityRepository repository) {
        super(repository);
    }
}
