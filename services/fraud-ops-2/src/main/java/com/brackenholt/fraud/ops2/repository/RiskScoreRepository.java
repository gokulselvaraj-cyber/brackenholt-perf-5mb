package com.brackenholt.fraud.ops2.repository;

import com.brackenholt.fraud.ops2.domain.RiskScore;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RiskScoreRepository {

    Optional<RiskScore> findById(String id);

    RiskScore save(RiskScore value);

    List<RiskScore> findByChannel(String channel);
    List<RiskScore> findByEffectiveDate(LocalDate effectiveDate);
    List<RiskScore> findByAccountId(String accountId);
    List<RiskScore> findByProductCode(String productCode);
    List<RiskScore> findByCustomerId(String customerId);
    List<RiskScore> findByRegion(String region);
    List<RiskScore> findByReasonCode(String reasonCode);
    List<RiskScore> findByExpiryDate(LocalDate expiryDate);
    List<RiskScore> findByNote(String note);
    List<RiskScore> findByApprovedBy(String approvedBy);
    List<RiskScore> findByCurrency(String currency);
}
