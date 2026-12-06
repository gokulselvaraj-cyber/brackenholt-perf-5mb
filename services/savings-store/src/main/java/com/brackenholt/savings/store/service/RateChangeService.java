package com.brackenholt.savings.store.service;

import com.brackenholt.savings.store.domain.RateChange;
import com.brackenholt.savings.store.repository.RateChangeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RateChange. Thresholds agreed with the savings product owner. */
public class RateChangeService {

    private final RateChangeRepository repository;

    public RateChangeService(RateChangeRepository repository) {
        this.repository = repository;
    }

    public RateChange create(RateChange rateChange) {
        List<String> problems = validate(rateChange);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(rateChange);
    }

    public List<String> validate(RateChange rateChange) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(rateChange)) {
            problems.add("RATE_C_01");
        }
        if (rule2Amount(rateChange)) {
            problems.add("RATE_C_02");
        }
        if (rule3Attempts(rateChange)) {
            problems.add("RATE_C_03");
        }
        if (rule4Term(rateChange)) {
            problems.add("RATE_C_04");
        }
        if (rule5Score(rateChange)) {
            problems.add("RATE_C_05");
        }
        if (rule6RatePercent(rateChange)) {
            problems.add("RATE_C_06");
        }
        if (rule7Priority(rateChange)) {
            problems.add("RATE_C_07");
        }
        if (rule8FeeAmount(rateChange)) {
            problems.add("RATE_C_08");
        }
        if (rule9LimitAmount(rateChange)) {
            problems.add("RATE_C_09");
        }
        if (rule10Amount(rateChange)) {
            problems.add("RATE_C_10");
        }
        if (rule11Attempts(rateChange)) {
            problems.add("RATE_C_11");
        }
        if (rule12Term(rateChange)) {
            problems.add("RATE_C_12");
        }
        if (rule13Score(rateChange)) {
            problems.add("RATE_C_13");
        }
        if (rule14RatePercent(rateChange)) {
            problems.add("RATE_C_14");
        }
        return problems;
    }

    /** RATE_C_01: limitAmount >= 2500. */
    boolean rule1LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_02: amount < 25000. */
    boolean rule2Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RATE_C_03: attempts > 14. */
    boolean rule3Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 14;
    }

    /** RATE_C_04: term < 39. */
    boolean rule4Term(RateChange rateChange) {
        return rateChange.getTerm() < 39;
    }

    /** RATE_C_05: score > 2. */
    boolean rule5Score(RateChange rateChange) {
        return rateChange.getScore() > 2;
    }

    /** RATE_C_06: ratePercent < 9.44. */
    boolean rule6RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("9.44")) < 0;
    }

    /** RATE_C_07: priority < 28. */
    boolean rule7Priority(RateChange rateChange) {
        return rateChange.getPriority() < 28;
    }

    /** RATE_C_08: feeAmount > 1000. */
    boolean rule8FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RATE_C_09: limitAmount < 250. */
    boolean rule9LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_10: amount < 1000. */
    boolean rule10Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RATE_C_11: attempts > 29. */
    boolean rule11Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 29;
    }

    /** RATE_C_12: term > 7. */
    boolean rule12Term(RateChange rateChange) {
        return rateChange.getTerm() > 7;
    }

    /** RATE_C_13: score >= 6. */
    boolean rule13Score(RateChange rateChange) {
        return rateChange.getScore() >= 6;
    }

    /** RATE_C_14: ratePercent < 16.72. */
    boolean rule14RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("16.72")) < 0;
    }
}
