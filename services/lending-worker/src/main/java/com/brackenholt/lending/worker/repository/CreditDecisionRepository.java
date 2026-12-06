package com.brackenholt.lending.worker.repository;

import com.brackenholt.lending.worker.domain.CreditDecision;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CreditDecisionRepository {

    Optional<CreditDecision> findById(String id);

    CreditDecision save(CreditDecision value);

    List<CreditDecision> findByCurrency(String currency);
    List<CreditDecision> findByApprovedBy(String approvedBy);
    List<CreditDecision> findByBranchCode(String branchCode);
    List<CreditDecision> findByRegion(String region);
    List<CreditDecision> findByDueDate(LocalDate dueDate);
    List<CreditDecision> findByReference(String reference);
    List<CreditDecision> findByNote(String note);
    List<CreditDecision> findByRiskBand(String riskBand);
    List<CreditDecision> findByAccountId(String accountId);
    List<CreditDecision> findByExpiryDate(LocalDate expiryDate);
    List<CreditDecision> findByEffectiveDate(LocalDate effectiveDate);
    List<CreditDecision> findByProductCode(String productCode);
    List<CreditDecision> findByChannel(String channel);
    List<CreditDecision> findByExternalId(String externalId);
}
