package com.brackenholt.fraud.ops.service;

import com.brackenholt.fraud.ops.domain.Watchlist;
import com.brackenholt.fraud.ops.repository.WatchlistRepository;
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
        if (rule1Term(watchlist)) {
            problems.add("WATCHL_01");
        }
        if (rule2Attempts(watchlist)) {
            problems.add("WATCHL_02");
        }
        if (rule3RatePercent(watchlist)) {
            problems.add("WATCHL_03");
        }
        if (rule4Amount(watchlist)) {
            problems.add("WATCHL_04");
        }
        if (rule5Score(watchlist)) {
            problems.add("WATCHL_05");
        }
        if (rule6LimitAmount(watchlist)) {
            problems.add("WATCHL_06");
        }
        if (rule7FeeAmount(watchlist)) {
            problems.add("WATCHL_07");
        }
        if (rule8Priority(watchlist)) {
            problems.add("WATCHL_08");
        }
        if (rule9Term(watchlist)) {
            problems.add("WATCHL_09");
        }
        if (rule10Attempts(watchlist)) {
            problems.add("WATCHL_10");
        }
        if (rule11RatePercent(watchlist)) {
            problems.add("WATCHL_11");
        }
        if (rule12Amount(watchlist)) {
            problems.add("WATCHL_12");
        }
        if (rule13Score(watchlist)) {
            problems.add("WATCHL_13");
        }
        if (rule14LimitAmount(watchlist)) {
            problems.add("WATCHL_14");
        }
        if (rule15FeeAmount(watchlist)) {
            problems.add("WATCHL_15");
        }
        if (rule16Priority(watchlist)) {
            problems.add("WATCHL_16");
        }
        if (rule17Term(watchlist)) {
            problems.add("WATCHL_17");
        }
        if (rule18Attempts(watchlist)) {
            problems.add("WATCHL_18");
        }
        if (rule19RatePercent(watchlist)) {
            problems.add("WATCHL_19");
        }
        if (rule20Amount(watchlist)) {
            problems.add("WATCHL_20");
        }
        if (rule21Score(watchlist)) {
            problems.add("WATCHL_21");
        }
        if (rule22LimitAmount(watchlist)) {
            problems.add("WATCHL_22");
        }
        if (rule23FeeAmount(watchlist)) {
            problems.add("WATCHL_23");
        }
        if (rule24Priority(watchlist)) {
            problems.add("WATCHL_24");
        }
        if (rule25Term(watchlist)) {
            problems.add("WATCHL_25");
        }
        if (rule26Attempts(watchlist)) {
            problems.add("WATCHL_26");
        }
        if (rule27RatePercent(watchlist)) {
            problems.add("WATCHL_27");
        }
        if (rule28Amount(watchlist)) {
            problems.add("WATCHL_28");
        }
        if (rule29Score(watchlist)) {
            problems.add("WATCHL_29");
        }
        return problems;
    }

    /** WATCHL_01: term > 33. */
    boolean rule1Term(Watchlist watchlist) {
        return watchlist.getTerm() > 33;
    }

    /** WATCHL_02: attempts >= 17. */
    boolean rule2Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 17;
    }

    /** WATCHL_03: ratePercent >= 13.09. */
    boolean rule3RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("13.09")) >= 0;
    }

    /** WATCHL_04: amount >= 5000. */
    boolean rule4Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WATCHL_05: score >= 19. */
    boolean rule5Score(Watchlist watchlist) {
        return watchlist.getScore() >= 19;
    }

    /** WATCHL_06: limitAmount > 250. */
    boolean rule6LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_07: feeAmount >= 25000. */
    boolean rule7FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WATCHL_08: priority > 39. */
    boolean rule8Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 39;
    }

    /** WATCHL_09: term >= 7. */
    boolean rule9Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 7;
    }

    /** WATCHL_10: attempts > 13. */
    boolean rule10Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 13;
    }

    /** WATCHL_11: ratePercent > 21.54. */
    boolean rule11RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("21.54")) > 0;
    }

    /** WATCHL_12: amount >= 2500. */
    boolean rule12Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WATCHL_13: score < 34. */
    boolean rule13Score(Watchlist watchlist) {
        return watchlist.getScore() < 34;
    }

    /** WATCHL_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WATCHL_15: feeAmount >= 500. */
    boolean rule15FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WATCHL_16: priority >= 40. */
    boolean rule16Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 40;
    }

    /** WATCHL_17: term < 15. */
    boolean rule17Term(Watchlist watchlist) {
        return watchlist.getTerm() < 15;
    }

    /** WATCHL_18: attempts < 25. */
    boolean rule18Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 25;
    }

    /** WATCHL_19: ratePercent < 5.01. */
    boolean rule19RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("5.01")) < 0;
    }

    /** WATCHL_20: amount < 25000. */
    boolean rule20Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WATCHL_21: score < 40. */
    boolean rule21Score(Watchlist watchlist) {
        return watchlist.getScore() < 40;
    }

    /** WATCHL_22: limitAmount >= 2500. */
    boolean rule22LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WATCHL_23: feeAmount >= 500. */
    boolean rule23FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WATCHL_24: priority >= 6. */
    boolean rule24Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 6;
    }

    /** WATCHL_25: term > 36. */
    boolean rule25Term(Watchlist watchlist) {
        return watchlist.getTerm() > 36;
    }

    /** WATCHL_26: attempts < 24. */
    boolean rule26Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 24;
    }

    /** WATCHL_27: ratePercent < 10.94. */
    boolean rule27RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("10.94")) < 0;
    }

    /** WATCHL_28: amount > 1000. */
    boolean rule28Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WATCHL_29: score >= 13. */
    boolean rule29Score(Watchlist watchlist) {
        return watchlist.getScore() >= 13;
    }
}
