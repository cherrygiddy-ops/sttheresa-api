package com.stTheresaSystem.organization.service;

import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import com.stTheresaSystem.organization.repository.SmallChristianCommunityRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class SmallChristianCommunityService extends AbstractCrudService<SmallChristianCommunity> {

    private final SmallChristianCommunityRepository repository;

    public SmallChristianCommunityService(SmallChristianCommunityRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<SmallChristianCommunity> findAllWithSubParish() {
        return repository.findAllWithSubParish();
    }

    @Transactional(readOnly = true)
    public SmallChristianCommunity findByIdWithSubParish(UUID id) {
        return repository.findByIdWithSubParish(id)
            .orElseThrow(() -> new IllegalArgumentException("Small Christian Community not found."));
    }
}