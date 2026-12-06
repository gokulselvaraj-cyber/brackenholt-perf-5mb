package com.brackenholt.cards.gateway.repository;

import com.brackenholt.cards.gateway.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByReference(String reference);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByStatus(String status);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByExternalId(String externalId);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByProductCode(String productCode);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByReasonCode(String reasonCode);
}
