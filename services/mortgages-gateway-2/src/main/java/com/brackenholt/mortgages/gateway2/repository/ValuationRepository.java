package com.brackenholt.mortgages.gateway2.repository;

import com.brackenholt.mortgages.gateway2.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByNote(String note);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByRegion(String region);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByCustomerId(String customerId);
}
