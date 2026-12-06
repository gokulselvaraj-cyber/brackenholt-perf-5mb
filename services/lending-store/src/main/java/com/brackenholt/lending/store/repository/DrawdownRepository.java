package com.brackenholt.lending.store.repository;

import com.brackenholt.lending.store.domain.Drawdown;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DrawdownRepository {

    Optional<Drawdown> findById(String id);

    Drawdown save(Drawdown value);

    List<Drawdown> findByReasonCode(String reasonCode);
    List<Drawdown> findByCurrency(String currency);
    List<Drawdown> findByDueDate(LocalDate dueDate);
    List<Drawdown> findByProductCode(String productCode);
    List<Drawdown> findByReference(String reference);
    List<Drawdown> findByExternalId(String externalId);
    List<Drawdown> findByRiskBand(String riskBand);
    List<Drawdown> findByRegion(String region);
    List<Drawdown> findByStatus(String status);
    List<Drawdown> findByChannel(String channel);
    List<Drawdown> findByExpiryDate(LocalDate expiryDate);
    List<Drawdown> findByEffectiveDate(LocalDate effectiveDate);
    List<Drawdown> findByCustomerId(String customerId);
    List<Drawdown> findByBranchCode(String branchCode);
}
