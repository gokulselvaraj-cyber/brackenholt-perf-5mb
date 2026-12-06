package com.brackenholt.rewards.admin.repository;

import com.brackenholt.rewards.admin.domain.Partner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> findById(String id);

    Partner save(Partner value);

    List<Partner> findByEffectiveDate(LocalDate effectiveDate);
    List<Partner> findByDueDate(LocalDate dueDate);
    List<Partner> findByBranchCode(String branchCode);
    List<Partner> findByStatus(String status);
    List<Partner> findByChannel(String channel);
    List<Partner> findByReference(String reference);
    List<Partner> findByExpiryDate(LocalDate expiryDate);
    List<Partner> findByCurrency(String currency);
    List<Partner> findByReasonCode(String reasonCode);
    List<Partner> findByRegion(String region);
    List<Partner> findByRiskBand(String riskBand);
}
