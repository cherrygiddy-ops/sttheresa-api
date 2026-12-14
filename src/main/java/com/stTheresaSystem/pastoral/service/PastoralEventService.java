package com.stTheresaSystem.pastoral.service;

import com.stTheresaSystem.pastoral.entity.PastoralEvent;
import com.stTheresaSystem.pastoral.repository.PastoralEventRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class PastoralEventService extends AbstractCrudService<PastoralEvent> {

    public PastoralEventService(PastoralEventRepository repository) {
        super(repository);
    }
}
