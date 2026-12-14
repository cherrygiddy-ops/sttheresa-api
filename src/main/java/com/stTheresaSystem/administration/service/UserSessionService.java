package com.stTheresaSystem.administration.service;

import com.stTheresaSystem.administration.entity.UserSession;
import com.stTheresaSystem.administration.repository.UserSessionRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class UserSessionService extends AbstractCrudService<UserSession> {

    public UserSessionService(UserSessionRepository repository) {
        super(repository);
    }
}
