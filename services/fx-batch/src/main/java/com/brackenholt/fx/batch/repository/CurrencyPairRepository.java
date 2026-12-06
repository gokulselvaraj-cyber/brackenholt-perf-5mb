package com.brackenholt.fx.batch.repository;

import com.brackenholt.fx.batch.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByExternalId(String externalId);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByAccountId(String accountId);
    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByExpiryDate(LocalDate expiryDate);
    List<CurrencyPair> findByReasonCode(String reasonCode);
    List<CurrencyPair> findByProductCode(String productCode);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
}
