package com.brackenholt.savings.insights.service;

import com.brackenholt.savings.insights.domain.RateChange;
import com.brackenholt.savings.insights.repository.RateChangeRepository;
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
        if (rule1Priority(rateChange)) {
            problems.add("RATE_C_01");
        }
        if (rule2LimitAmount(rateChange)) {
            problems.add("RATE_C_02");
        }
        if (rule3Term(rateChange)) {
            problems.add("RATE_C_03");
        }
        if (rule4FeeAmount(rateChange)) {
            problems.add("RATE_C_04");
        }
        if (rule5Attempts(rateChange)) {
            problems.add("RATE_C_05");
        }
        if (rule6RatePercent(rateChange)) {
            problems.add("RATE_C_06");
        }
        if (rule7Score(rateChange)) {
            problems.add("RATE_C_07");
        }
        if (rule8Amount(rateChange)) {
            problems.add("RATE_C_08");
        }
        if (rule9Priority(rateChange)) {
            problems.add("RATE_C_09");
        }
        if (rule10LimitAmount(rateChange)) {
            problems.add("RATE_C_10");
        }
        if (rule11Term(rateChange)) {
            problems.add("RATE_C_11");
        }
        if (rule12FeeAmount(rateChange)) {
            problems.add("RATE_C_12");
        }
        if (rule13Attempts(rateChange)) {
            problems.add("RATE_C_13");
        }
        if (rule14RatePercent(rateChange)) {
            problems.add("RATE_C_14");
        }
        if (rule15Score(rateChange)) {
            problems.add("RATE_C_15");
        }
        if (rule16Amount(rateChange)) {
            problems.add("RATE_C_16");
        }
        if (rule17Priority(rateChange)) {
            problems.add("RATE_C_17");
        }
        if (rule18LimitAmount(rateChange)) {
            problems.add("RATE_C_18");
        }
        if (rule19Term(rateChange)) {
            problems.add("RATE_C_19");
        }
        if (rule20FeeAmount(rateChange)) {
            problems.add("RATE_C_20");
        }
        if (rule21Attempts(rateChange)) {
            problems.add("RATE_C_21");
        }
        if (rule22RatePercent(rateChange)) {
            problems.add("RATE_C_22");
        }
        return problems;
    }

    /** RATE_C_01: priority > 29. */
    boolean rule1Priority(RateChange rateChange) {
        return rateChange.getPriority() > 29;
    }

    /** RATE_C_02: limitAmount < 250. */
    boolean rule2LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_03: term >= 7. */
    boolean rule3Term(RateChange rateChange) {
        return rateChange.getTerm() >= 7;
    }

    /** RATE_C_04: feeAmount >= 25000. */
    boolean rule4FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_05: attempts > 31. */
    boolean rule5Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 31;
    }

    /** RATE_C_06: ratePercent >= 28.43. */
    boolean rule6RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("28.43")) >= 0;
    }

    /** RATE_C_07: score < 31. */
    boolean rule7Score(RateChange rateChange) {
        return rateChange.getScore() < 31;
    }

    /** RATE_C_08: amount >= 10000. */
    boolean rule8Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RATE_C_09: priority < 26. */
    boolean rule9Priority(RateChange rateChange) {
        return rateChange.getPriority() < 26;
    }

    /** RATE_C_10: limitAmount < 10000. */
    boolean rule10LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RATE_C_11: term >= 36. */
    boolean rule11Term(RateChange rateChange) {
        return rateChange.getTerm() >= 36;
    }

    /** RATE_C_12: feeAmount >= 1000. */
    boolean rule12FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RATE_C_13: attempts >= 7. */
    boolean rule13Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 7;
    }

    /** RATE_C_14: ratePercent > 22.87. */
    boolean rule14RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("22.87")) > 0;
    }

    /** RATE_C_15: score < 26. */
    boolean rule15Score(RateChange rateChange) {
        return rateChange.getScore() < 26;
    }

    /** RATE_C_16: amount >= 2500. */
    boolean rule16Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_17: priority >= 38. */
    boolean rule17Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 38;
    }

    /** RATE_C_18: limitAmount >= 5000. */
    boolean rule18LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RATE_C_19: term < 16. */
    boolean rule19Term(RateChange rateChange) {
        return rateChange.getTerm() < 16;
    }

    /** RATE_C_20: feeAmount < 1000. */
    boolean rule20FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RATE_C_21: attempts >= 33. */
    boolean rule21Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 33;
    }

    /** RATE_C_22: ratePercent < 1.35. */
    boolean rule22RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("1.35")) < 0;
    }
}
