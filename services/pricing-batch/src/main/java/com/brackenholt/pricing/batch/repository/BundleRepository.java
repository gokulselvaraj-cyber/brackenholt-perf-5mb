package com.brackenholt.pricing.batch.repository;

import com.brackenholt.pricing.batch.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByRegion(String region);
    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByChannel(String channel);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByStatus(String status);
    List<Bundle> findByExternalId(String externalId);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByNote(String note);
}
