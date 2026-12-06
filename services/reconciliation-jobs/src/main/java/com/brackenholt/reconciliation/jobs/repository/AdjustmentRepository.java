package com.brackenholt.reconciliation.jobs.repository;

import com.brackenholt.reconciliation.jobs.domain.Adjustment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AdjustmentRepository {

    Optional<Adjustment> findById(String id);

    Adjustment save(Adjustment value);

    List<Adjustment> findByNote(String note);
    List<Adjustment> findByProductCode(String productCode);
    List<Adjustment> findByDueDate(LocalDate dueDate);
    List<Adjustment> findByCustomerId(String customerId);
    List<Adjustment> findByStatus(String status);
    List<Adjustment> findByRiskBand(String riskBand);
    List<Adjustment> findByChannel(String channel);
    List<Adjustment> findByRegion(String region);
    List<Adjustment> findByExpiryDate(LocalDate expiryDate);
    List<Adjustment> findByCurrency(String currency);
    List<Adjustment> findByExternalId(String externalId);
    List<Adjustment> findByReasonCode(String reasonCode);
    List<Adjustment> findByApprovedBy(String approvedBy);
    List<Adjustment> findByBranchCode(String branchCode);
}
