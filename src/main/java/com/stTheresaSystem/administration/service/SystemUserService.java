package com.stTheresaSystem.administration.service;

import com.stTheresaSystem.administration.entity.SystemUser;
import com.stTheresaSystem.administration.repository.SystemUserRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class SystemUserService extends AbstractCrudService<SystemUser> {

    public SystemUserService(SystemUserRepository repository) {
        super(repository);
    }
}
