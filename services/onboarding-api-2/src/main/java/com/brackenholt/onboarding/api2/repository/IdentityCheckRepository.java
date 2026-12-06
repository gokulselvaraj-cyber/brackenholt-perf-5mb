package com.brackenholt.onboarding.api2.repository;

import com.brackenholt.onboarding.api2.domain.IdentityCheck;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IdentityCheckRepository {

    Optional<IdentityCheck> findById(String id);

    IdentityCheck save(IdentityCheck value);

    List<IdentityCheck> findByAccountId(String accountId);
    List<IdentityCheck> findByApprovedBy(String approvedBy);
    List<IdentityCheck> findByDueDate(LocalDate dueDate);
    List<IdentityCheck> findByStatus(String status);
    List<IdentityCheck> findByRegion(String region);
    List<IdentityCheck> findByReasonCode(String reasonCode);
    List<IdentityCheck> findByProductCode(String productCode);
    List<IdentityCheck> findByReference(String reference);
    List<IdentityCheck> findByNote(String note);
    List<IdentityCheck> findByExternalId(String externalId);
    List<IdentityCheck> findByCurrency(String currency);
}
