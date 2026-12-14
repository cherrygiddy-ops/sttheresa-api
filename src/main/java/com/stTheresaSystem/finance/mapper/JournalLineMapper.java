package com.stTheresaSystem.finance.mapper;

import com.stTheresaSystem.finance.dto.JournalLineRequest;
import com.stTheresaSystem.finance.dto.JournalLineResponse;
import com.stTheresaSystem.finance.entity.Fund;
import com.stTheresaSystem.finance.entity.JournalEntry;
import com.stTheresaSystem.finance.entity.JournalLine;
import com.stTheresaSystem.finance.entity.LedgerAccount;

public final class JournalLineMapper {

    private JournalLineMapper() {}

    public static JournalLine toEntity(
            JournalLineRequest request,
            JournalEntry journalEntry,
            LedgerAccount ledgerAccount,
            Fund fund
    ) {
        JournalLine entity = new JournalLine();
        updateEntity(entity, request, journalEntry, ledgerAccount, fund);
        return entity;
    }

    public static void updateEntity(
            JournalLine entity,
            JournalLineRequest request,
            JournalEntry journalEntry,
            LedgerAccount ledgerAccount,
            Fund fund
    ) {
        entity.setJournalEntry(journalEntry);
        entity.setLedgerAccount(ledgerAccount);
        entity.setFund(fund);
        entity.setDebitAmount(request.debitAmount());
        entity.setCreditAmount(request.creditAmount());
        entity.setDescription(request.description());
    }

    public static JournalLineResponse toResponse(JournalLine entity) {
        return new JournalLineResponse(
                entity.getId(),
                entity.getJournalEntry().getId(),
                entity.getLedgerAccount().getId(),
                entity.getLedgerAccount().getAccountName(),
                entity.getDebitAmount(),
                entity.getCreditAmount(),
                entity.getFund() != null ? entity.getFund().getId() : null,
                entity.getFund() != null ? entity.getFund().getName() : null,
                entity.getDescription()
        );
    }
}