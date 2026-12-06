package com.brackenholt.fraud.adapter.repository;

import com.brackenholt.fraud.adapter.domain.Watchlist;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WatchlistRepository {

    Optional<Watchlist> findById(String id);

    Watchlist save(Watchlist value);

    List<Watchlist> findByRiskBand(String riskBand);
    List<Watchlist> findByStatus(String status);
    List<Watchlist> findByAccountId(String accountId);
    List<Watchlist> findByReasonCode(String reasonCode);
    List<Watchlist> findByBranchCode(String branchCode);
    List<Watchlist> findByEffectiveDate(LocalDate effectiveDate);
    List<Watchlist> findByCurrency(String currency);
    List<Watchlist> findByReference(String reference);
    List<Watchlist> findByProductCode(String productCode);
    List<Watchlist> findByRegion(String region);
    List<Watchlist> findByCustomerId(String customerId);
    List<Watchlist> findByChannel(String channel);
}
