package com.brackenholt.fx.worker5.repository;

import com.brackenholt.fx.worker5.domain.FxQuote;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxQuoteRepository {

    Optional<FxQuote> findById(String id);

    FxQuote save(FxQuote value);

    List<FxQuote> findByExternalId(String externalId);
    List<FxQuote> findByExpiryDate(LocalDate expiryDate);
    List<FxQuote> findByCurrency(String currency);
    List<FxQuote> findByDueDate(LocalDate dueDate);
    List<FxQuote> findByEffectiveDate(LocalDate effectiveDate);
    List<FxQuote> findByReasonCode(String reasonCode);
    List<FxQuote> findByAccountId(String accountId);
    List<FxQuote> findByChannel(String channel);
    List<FxQuote> findByCustomerId(String customerId);
    List<FxQuote> findByRiskBand(String riskBand);
    List<FxQuote> findByBranchCode(String branchCode);
    List<FxQuote> findByNote(String note);
}
