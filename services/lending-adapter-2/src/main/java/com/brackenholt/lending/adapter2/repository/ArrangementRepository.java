package com.brackenholt.lending.adapter2.repository;

import com.brackenholt.lending.adapter2.domain.Arrangement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrangementRepository {

    Optional<Arrangement> findById(String id);

    Arrangement save(Arrangement value);

    List<Arrangement> findByEffectiveDate(LocalDate effectiveDate);
    List<Arrangement> findByReasonCode(String reasonCode);
    List<Arrangement> findByCurrency(String currency);
    List<Arrangement> findByRegion(String region);
    List<Arrangement> findByReference(String reference);
    List<Arrangement> findByCustomerId(String customerId);
    List<Arrangement> findByNote(String note);
    List<Arrangement> findByRiskBand(String riskBand);
    List<Arrangement> findByApprovedBy(String approvedBy);
    List<Arrangement> findByProductCode(String productCode);
    List<Arrangement> findByChannel(String channel);
    List<Arrangement> findByExpiryDate(LocalDate expiryDate);
    List<Arrangement> findByBranchCode(String branchCode);
    List<Arrangement> findByDueDate(LocalDate dueDate);
}
