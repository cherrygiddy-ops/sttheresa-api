package com.stTheresaSystem.common.service;

import com.stTheresaSystem.common.entity.BaseEntity;
import com.stTheresaSystem.common.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Transactional
public abstract class AbstractCrudService<T extends BaseEntity> {

    protected final JpaRepository<T, UUID> repository;

    protected AbstractCrudService(JpaRepository<T, UUID> repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public T findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Record not found with ID: " + id
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<T> findAll() {
        return repository.findAll();
    }

    public T save(T entity) {
        return repository.save(entity);
    }

    @Transactional(readOnly = true)
    public boolean existsById(UUID id) {
        return repository.existsById(id);
    }
}
