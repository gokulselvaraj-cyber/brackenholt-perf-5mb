package com.brackenholt.treasury.sync.repository;

import com.brackenholt.treasury.sync.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByRegion(String region);
}
