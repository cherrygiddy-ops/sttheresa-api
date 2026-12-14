package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.FundTransfer;
import com.stTheresaSystem.finance.repository.FundTransferRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FundTransferService extends AbstractCrudService<FundTransfer> {

    public FundTransferService(FundTransferRepository repository) {
        super(repository);
    }
}
