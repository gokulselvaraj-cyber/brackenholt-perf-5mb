package com.brackenholt.reporting.worker.repository;

import com.brackenholt.reporting.worker.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByChannel(String channel);
    List<Extract> findByReference(String reference);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByCurrency(String currency);
    List<Extract> findByNote(String note);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByRegion(String region);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByStatus(String status);
    List<Extract> findByApprovedBy(String approvedBy);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByExternalId(String externalId);
}
