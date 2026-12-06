package com.brackenholt.treasury.sync.repository;

import com.brackenholt.treasury.sync.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByProductCode(String productCode);
    List<LiquidityPosition> findByExternalId(String externalId);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByBranchCode(String branchCode);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByCurrency(String currency);
    List<LiquidityPosition> findByReasonCode(String reasonCode);
    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByReference(String reference);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByRegion(String region);
}
