package com.brackenholt.fraud.adapter.repository;

import com.brackenholt.fraud.adapter.domain.RiskScore;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RiskScoreRepository {

    Optional<RiskScore> findById(String id);

    RiskScore save(RiskScore value);

    List<RiskScore> findByDueDate(LocalDate dueDate);
    List<RiskScore> findByProductCode(String productCode);
    List<RiskScore> findByExpiryDate(LocalDate expiryDate);
    List<RiskScore> findByCustomerId(String customerId);
    List<RiskScore> findByNote(String note);
    List<RiskScore> findByBranchCode(String branchCode);
    List<RiskScore> findByReasonCode(String reasonCode);
    List<RiskScore> findByAccountId(String accountId);
    List<RiskScore> findByStatus(String status);
    List<RiskScore> findByRegion(String region);
    List<RiskScore> findByReference(String reference);
}
