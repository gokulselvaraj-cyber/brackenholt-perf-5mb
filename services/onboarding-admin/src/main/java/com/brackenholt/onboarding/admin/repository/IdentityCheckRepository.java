package com.brackenholt.onboarding.admin.repository;

import com.brackenholt.onboarding.admin.domain.IdentityCheck;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IdentityCheckRepository {

    Optional<IdentityCheck> findById(String id);

    IdentityCheck save(IdentityCheck value);

    List<IdentityCheck> findByExternalId(String externalId);
    List<IdentityCheck> findByCurrency(String currency);
    List<IdentityCheck> findByRegion(String region);
    List<IdentityCheck> findByBranchCode(String branchCode);
    List<IdentityCheck> findByStatus(String status);
    List<IdentityCheck> findByDueDate(LocalDate dueDate);
    List<IdentityCheck> findByCustomerId(String customerId);
    List<IdentityCheck> findByExpiryDate(LocalDate expiryDate);
    List<IdentityCheck> findByRiskBand(String riskBand);
    List<IdentityCheck> findByProductCode(String productCode);
    List<IdentityCheck> findByEffectiveDate(LocalDate effectiveDate);
    List<IdentityCheck> findByChannel(String channel);
}
