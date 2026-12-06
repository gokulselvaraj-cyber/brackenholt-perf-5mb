package com.brackenholt.reconciliation.jobs.repository;

import com.brackenholt.reconciliation.jobs.domain.MatchGroup;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MatchGroupRepository {

    Optional<MatchGroup> findById(String id);

    MatchGroup save(MatchGroup value);

    List<MatchGroup> findByAccountId(String accountId);
    List<MatchGroup> findByReference(String reference);
    List<MatchGroup> findByProductCode(String productCode);
    List<MatchGroup> findByCurrency(String currency);
    List<MatchGroup> findByApprovedBy(String approvedBy);
    List<MatchGroup> findByEffectiveDate(LocalDate effectiveDate);
    List<MatchGroup> findByDueDate(LocalDate dueDate);
    List<MatchGroup> findByRiskBand(String riskBand);
    List<MatchGroup> findByRegion(String region);
    List<MatchGroup> findByReasonCode(String reasonCode);
    List<MatchGroup> findByChannel(String channel);
}
