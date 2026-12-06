package com.brackenholt.fx.worker5.repository;

import com.brackenholt.fx.worker5.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByProductCode(String productCode);
    List<CurrencyPair> findByRegion(String region);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByRiskBand(String riskBand);
    List<CurrencyPair> findByReference(String reference);
    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByChannel(String channel);
    List<CurrencyPair> findByStatus(String status);
}
