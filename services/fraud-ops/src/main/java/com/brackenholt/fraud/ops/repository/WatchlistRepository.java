package com.brackenholt.fraud.ops.repository;

import com.brackenholt.fraud.ops.domain.Watchlist;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WatchlistRepository {

    Optional<Watchlist> findById(String id);

    Watchlist save(Watchlist value);

    List<Watchlist> findByNote(String note);
    List<Watchlist> findByEffectiveDate(LocalDate effectiveDate);
    List<Watchlist> findByExternalId(String externalId);
    List<Watchlist> findByAccountId(String accountId);
    List<Watchlist> findByCurrency(String currency);
    List<Watchlist> findByRegion(String region);
    List<Watchlist> findByRiskBand(String riskBand);
    List<Watchlist> findByChannel(String channel);
    List<Watchlist> findByStatus(String status);
    List<Watchlist> findByReference(String reference);
    List<Watchlist> findByBranchCode(String branchCode);
    List<Watchlist> findByDueDate(LocalDate dueDate);
    List<Watchlist> findByApprovedBy(String approvedBy);
    List<Watchlist> findByCustomerId(String customerId);
}
