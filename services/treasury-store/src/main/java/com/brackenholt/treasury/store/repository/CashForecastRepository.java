package com.brackenholt.treasury.store.repository;

import com.brackenholt.treasury.store.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
}
