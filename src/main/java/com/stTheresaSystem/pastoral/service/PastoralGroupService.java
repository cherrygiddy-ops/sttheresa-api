package com.stTheresaSystem.pastoral.service;

import com.stTheresaSystem.pastoral.entity.PastoralGroup;
import com.stTheresaSystem.pastoral.repository.PastoralGroupRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class PastoralGroupService extends AbstractCrudService<PastoralGroup> {

    public PastoralGroupService(PastoralGroupRepository repository) {
        super(repository);
    }
}
