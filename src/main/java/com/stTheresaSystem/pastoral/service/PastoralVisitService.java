package com.stTheresaSystem.pastoral.service;

import com.stTheresaSystem.pastoral.entity.PastoralVisit;
import com.stTheresaSystem.pastoral.repository.PastoralVisitRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class PastoralVisitService extends AbstractCrudService<PastoralVisit> {

    public PastoralVisitService(PastoralVisitRepository repository) {
        super(repository);
    }
}
