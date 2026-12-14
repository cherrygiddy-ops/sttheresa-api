package com.stTheresaSystem.membership.service;

import com.stTheresaSystem.membership.entity.FamilyMember;
import com.stTheresaSystem.membership.repository.FamilyMemberRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FamilyMemberService extends AbstractCrudService<FamilyMember> {

    public FamilyMemberService(FamilyMemberRepository repository) {
        super(repository);
    }
}
