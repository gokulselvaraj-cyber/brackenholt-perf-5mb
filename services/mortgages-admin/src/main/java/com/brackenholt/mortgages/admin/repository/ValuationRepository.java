package com.brackenholt.mortgages.admin.repository;

import com.brackenholt.mortgages.admin.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByRegion(String region);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
}
