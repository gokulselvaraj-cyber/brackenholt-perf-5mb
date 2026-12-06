package com.brackenholt.rewards.admin.repository;

import com.brackenholt.rewards.admin.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByNote(String note);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByStatus(String status);
}
