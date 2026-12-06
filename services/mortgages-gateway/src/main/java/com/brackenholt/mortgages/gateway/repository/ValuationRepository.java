package com.brackenholt.mortgages.gateway.repository;

import com.brackenholt.mortgages.gateway.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByNote(String note);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByExternalId(String externalId);
}
