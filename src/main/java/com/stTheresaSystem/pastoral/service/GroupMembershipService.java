package com.stTheresaSystem.pastoral.service;

import com.stTheresaSystem.pastoral.entity.GroupMembership;
import com.stTheresaSystem.pastoral.repository.GroupMembershipRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class GroupMembershipService extends AbstractCrudService<GroupMembership> {

    public GroupMembershipService(GroupMembershipRepository repository) {
        super(repository);
    }
}
