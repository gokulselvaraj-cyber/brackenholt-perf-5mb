package com.brackenholt.reconciliation.api.repository;

import com.brackenholt.reconciliation.api.domain.MatchGroup;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MatchGroupRepository {

    Optional<MatchGroup> findById(String id);

    MatchGroup save(MatchGroup value);

    List<MatchGroup> findByCustomerId(String customerId);
    List<MatchGroup> findByExpiryDate(LocalDate expiryDate);
    List<MatchGroup> findByDueDate(LocalDate dueDate);
    List<MatchGroup> findByRiskBand(String riskBand);
    List<MatchGroup> findByProductCode(String productCode);
    List<MatchGroup> findByRegion(String region);
    List<MatchGroup> findByExternalId(String externalId);
    List<MatchGroup> findByStatus(String status);
    List<MatchGroup> findByEffectiveDate(LocalDate effectiveDate);
    List<MatchGroup> findByCurrency(String currency);
    List<MatchGroup> findByReference(String reference);
    List<MatchGroup> findByApprovedBy(String approvedBy);
}
