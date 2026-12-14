package com.stTheresaSystem.pastoral.service;

import com.stTheresaSystem.pastoral.entity.ProgrammeParticipation;
import com.stTheresaSystem.pastoral.repository.ProgrammeParticipationRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ProgrammeParticipationService extends AbstractCrudService<ProgrammeParticipation> {

    public ProgrammeParticipationService(ProgrammeParticipationRepository repository) {
        super(repository);
    }
}
