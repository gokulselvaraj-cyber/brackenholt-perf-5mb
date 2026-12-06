package com.brackenholt.fraud.ops2.service;

import com.brackenholt.fraud.ops2.domain.Watchlist;
import com.brackenholt.fraud.ops2.repository.WatchlistRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Watchlist. Thresholds agreed with the fraud product owner. */
public class WatchlistService {

    private final WatchlistRepository repository;

    public WatchlistService(WatchlistRepository repository) {
        this.repository = repository;
    }

    public Watchlist create(Watchlist watchlist) {
        List<String> problems = validate(watchlist);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(watchlist);
    }

    public List<String> validate(Watchlist watchlist) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(watchlist)) {
            problems.add("WATCHL_01");
        }
        if (rule2Term(watchlist)) {
            problems.add("WATCHL_02");
        }
        if (rule3LimitAmount(watchlist)) {
            problems.add("WATCHL_03");
        }
        if (rule4Amount(watchlist)) {
            problems.add("WATCHL_04");
        }
        if (rule5RatePercent(watchlist)) {
            problems.add("WATCHL_05");
        }
        if (rule6Priority(watchlist)) {
            problems.add("WATCHL_06");
        }
        if (rule7Attempts(watchlist)) {
            problems.add("WATCHL_07");
        }
        return problems;
    }

    /** WATCHL_01: feeAmount >= 2500. */
    boolean rule1FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WATCHL_02: term >= 19. */
    boolean rule2Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 19;
    }

    /** WATCHL_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WATCHL_04: amount > 10000. */
    boolean rule4Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WATCHL_05: ratePercent < 9.49. */
    boolean rule5RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("9.49")) < 0;
    }

    /** WATCHL_06: priority < 40. */
    boolean rule6Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 40;
    }

    /** WATCHL_07: attempts < 20. */
    boolean rule7Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 20;
    }
}
