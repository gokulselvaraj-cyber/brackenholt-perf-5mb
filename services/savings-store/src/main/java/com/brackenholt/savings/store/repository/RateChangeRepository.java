package com.brackenholt.savings.store.repository;

import com.brackenholt.savings.store.domain.RateChange;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RateChangeRepository {

    Optional<RateChange> findById(String id);

    RateChange save(RateChange value);

    List<RateChange> findByReasonCode(String reasonCode);
    List<RateChange> findByNote(String note);
    List<RateChange> findByExpiryDate(LocalDate expiryDate);
    List<RateChange> findByRegion(String region);
    List<RateChange> findByProductCode(String productCode);
    List<RateChange> findByRiskBand(String riskBand);
    List<RateChange> findByBranchCode(String branchCode);
    List<RateChange> findByReference(String reference);
    List<RateChange> findByChannel(String channel);
    List<RateChange> findByStatus(String status);
    List<RateChange> findByCustomerId(String customerId);
    List<RateChange> findByDueDate(LocalDate dueDate);
    List<RateChange> findByAccountId(String accountId);
    List<RateChange> findByExternalId(String externalId);
    List<RateChange> findByEffectiveDate(LocalDate effectiveDate);
}
