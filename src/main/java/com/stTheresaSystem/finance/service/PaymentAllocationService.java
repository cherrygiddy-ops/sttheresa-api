package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.PaymentAllocation;
import com.stTheresaSystem.finance.repository.PaymentAllocationRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class PaymentAllocationService extends AbstractCrudService<PaymentAllocation> {

    public PaymentAllocationService(PaymentAllocationRepository repository) {
        super(repository);
    }
}
