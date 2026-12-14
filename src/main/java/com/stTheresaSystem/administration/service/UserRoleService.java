package com.stTheresaSystem.administration.service;

import com.stTheresaSystem.administration.entity.UserRole;
import com.stTheresaSystem.administration.repository.UserRoleRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class UserRoleService extends AbstractCrudService<UserRole> {

    public UserRoleService(UserRoleRepository repository) {
        super(repository);
    }
}
