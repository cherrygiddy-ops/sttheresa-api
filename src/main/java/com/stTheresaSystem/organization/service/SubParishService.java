package com.stTheresaSystem.organization.service;

import com.stTheresaSystem.organization.entity.SubParish;
import com.stTheresaSystem.organization.repository.SubParishRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class SubParishService extends AbstractCrudService<SubParish> {

    public SubParishService(SubParishRepository repository) {
        super(repository);
    }
}
