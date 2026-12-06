package com.brackenholt.onboarding.events2.repository;

import com.brackenholt.onboarding.events2.domain.IdentityCheck;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IdentityCheckRepository {

    Optional<IdentityCheck> findById(String id);

    IdentityCheck save(IdentityCheck value);

    List<IdentityCheck> findByCurrency(String currency);
    List<IdentityCheck> findByDueDate(LocalDate dueDate);
    List<IdentityCheck> findByReasonCode(String reasonCode);
    List<IdentityCheck> findByApprovedBy(String approvedBy);
    List<IdentityCheck> findByRiskBand(String riskBand);
    List<IdentityCheck> findByCustomerId(String customerId);
    List<IdentityCheck> findByChannel(String channel);
    List<IdentityCheck> findByReference(String reference);
    List<IdentityCheck> findByEffectiveDate(LocalDate effectiveDate);
    List<IdentityCheck> findByNote(String note);
    List<IdentityCheck> findByStatus(String status);
    List<IdentityCheck> findByRegion(String region);
}
