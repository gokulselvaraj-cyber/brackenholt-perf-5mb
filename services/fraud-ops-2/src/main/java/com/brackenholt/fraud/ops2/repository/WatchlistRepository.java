package com.brackenholt.fraud.ops2.repository;

import com.brackenholt.fraud.ops2.domain.Watchlist;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WatchlistRepository {

    Optional<Watchlist> findById(String id);

    Watchlist save(Watchlist value);

    List<Watchlist> findByCustomerId(String customerId);
    List<Watchlist> findByReasonCode(String reasonCode);
    List<Watchlist> findByExternalId(String externalId);
    List<Watchlist> findByRiskBand(String riskBand);
    List<Watchlist> findByProductCode(String productCode);
    List<Watchlist> findByCurrency(String currency);
    List<Watchlist> findByExpiryDate(LocalDate expiryDate);
    List<Watchlist> findByRegion(String region);
    List<Watchlist> findByApprovedBy(String approvedBy);
    List<Watchlist> findByEffectiveDate(LocalDate effectiveDate);
    List<Watchlist> findByNote(String note);
    List<Watchlist> findByDueDate(LocalDate dueDate);
    List<Watchlist> findByStatus(String status);
    List<Watchlist> findByChannel(String channel);
}
