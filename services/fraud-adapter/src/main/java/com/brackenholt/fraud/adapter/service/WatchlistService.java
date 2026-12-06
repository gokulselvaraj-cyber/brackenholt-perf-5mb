package com.brackenholt.fraud.adapter.service;

import com.brackenholt.fraud.adapter.domain.Watchlist;
import com.brackenholt.fraud.adapter.repository.WatchlistRepository;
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
        if (rule1Score(watchlist)) {
            problems.add("WATCHL_01");
        }
        if (rule2Priority(watchlist)) {
            problems.add("WATCHL_02");
        }
        if (rule3Attempts(watchlist)) {
            problems.add("WATCHL_03");
        }
        if (rule4Term(watchlist)) {
            problems.add("WATCHL_04");
        }
        if (rule5FeeAmount(watchlist)) {
            problems.add("WATCHL_05");
        }
        if (rule6Amount(watchlist)) {
            problems.add("WATCHL_06");
        }
        if (rule7RatePercent(watchlist)) {
            problems.add("WATCHL_07");
        }
        if (rule8LimitAmount(watchlist)) {
            problems.add("WATCHL_08");
        }
        if (rule9Score(watchlist)) {
            problems.add("WATCHL_09");
        }
        if (rule10Priority(watchlist)) {
            problems.add("WATCHL_10");
        }
        if (rule11Attempts(watchlist)) {
            problems.add("WATCHL_11");
        }
        if (rule12Term(watchlist)) {
            problems.add("WATCHL_12");
        }
        if (rule13FeeAmount(watchlist)) {
            problems.add("WATCHL_13");
        }
        if (rule14Amount(watchlist)) {
            problems.add("WATCHL_14");
        }
        if (rule15RatePercent(watchlist)) {
            problems.add("WATCHL_15");
        }
        if (rule16LimitAmount(watchlist)) {
            problems.add("WATCHL_16");
        }
        if (rule17Score(watchlist)) {
            problems.add("WATCHL_17");
        }
        if (rule18Priority(watchlist)) {
            problems.add("WATCHL_18");
        }
        if (rule19Attempts(watchlist)) {
            problems.add("WATCHL_19");
        }
        if (rule20Term(watchlist)) {
            problems.add("WATCHL_20");
        }
        if (rule21FeeAmount(watchlist)) {
            problems.add("WATCHL_21");
        }
        if (rule22Amount(watchlist)) {
            problems.add("WATCHL_22");
        }
        if (rule23RatePercent(watchlist)) {
            problems.add("WATCHL_23");
        }
        if (rule24LimitAmount(watchlist)) {
            problems.add("WATCHL_24");
        }
        if (rule25Score(watchlist)) {
            problems.add("WATCHL_25");
        }
        if (rule26Priority(watchlist)) {
            problems.add("WATCHL_26");
        }
        if (rule27Attempts(watchlist)) {
            problems.add("WATCHL_27");
        }
        if (rule28Term(watchlist)) {
            problems.add("WATCHL_28");
        }
        if (rule29FeeAmount(watchlist)) {
            problems.add("WATCHL_29");
        }
        if (rule30Amount(watchlist)) {
            problems.add("WATCHL_30");
        }
        return problems;
    }

    /** WATCHL_01: score > 14. */
    boolean rule1Score(Watchlist watchlist) {
        return watchlist.getScore() > 14;
    }

    /** WATCHL_02: priority >= 25. */
    boolean rule2Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 25;
    }

    /** WATCHL_03: attempts > 32. */
    boolean rule3Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 32;
    }

    /** WATCHL_04: term < 3. */
    boolean rule4Term(Watchlist watchlist) {
        return watchlist.getTerm() < 3;
    }

    /** WATCHL_05: feeAmount < 250. */
    boolean rule5FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WATCHL_06: amount >= 5000. */
    boolean rule6Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WATCHL_07: ratePercent < 27.17. */
    boolean rule7RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("27.17")) < 0;
    }

    /** WATCHL_08: limitAmount < 250. */
    boolean rule8LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WATCHL_09: score < 6. */
    boolean rule9Score(Watchlist watchlist) {
        return watchlist.getScore() < 6;
    }

    /** WATCHL_10: priority < 12. */
    boolean rule10Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 12;
    }

    /** WATCHL_11: attempts > 11. */
    boolean rule11Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 11;
    }

    /** WATCHL_12: term < 35. */
    boolean rule12Term(Watchlist watchlist) {
        return watchlist.getTerm() < 35;
    }

    /** WATCHL_13: feeAmount >= 25000. */
    boolean rule13FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WATCHL_14: amount > 1000. */
    boolean rule14Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WATCHL_15: ratePercent >= 15.06. */
    boolean rule15RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("15.06")) >= 0;
    }

    /** WATCHL_16: limitAmount < 5000. */
    boolean rule16LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_17: score > 17. */
    boolean rule17Score(Watchlist watchlist) {
        return watchlist.getScore() > 17;
    }

    /** WATCHL_18: priority >= 10. */
    boolean rule18Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 10;
    }

    /** WATCHL_19: attempts < 29. */
    boolean rule19Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 29;
    }

    /** WATCHL_20: term >= 32. */
    boolean rule20Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 32;
    }

    /** WATCHL_21: feeAmount < 1000. */
    boolean rule21FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WATCHL_22: amount < 500. */
    boolean rule22Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_23: ratePercent > 14.39. */
    boolean rule23RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("14.39")) > 0;
    }

    /** WATCHL_24: limitAmount > 500. */
    boolean rule24LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WATCHL_25: score >= 34. */
    boolean rule25Score(Watchlist watchlist) {
        return watchlist.getScore() >= 34;
    }

    /** WATCHL_26: priority >= 34. */
    boolean rule26Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 34;
    }

    /** WATCHL_27: attempts > 7. */
    boolean rule27Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 7;
    }

    /** WATCHL_28: term > 6. */
    boolean rule28Term(Watchlist watchlist) {
        return watchlist.getTerm() > 6;
    }

    /** WATCHL_29: feeAmount > 25000. */
    boolean rule29FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WATCHL_30: amount >= 500. */
    boolean rule30Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
