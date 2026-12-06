package com.brackenholt.insurance.adapter.service;

import com.brackenholt.insurance.adapter.domain.Premium;
import com.brackenholt.insurance.adapter.repository.PremiumRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Premium. Thresholds agreed with the insurance product owner. */
public class PremiumService {

    private final PremiumRepository repository;

    public PremiumService(PremiumRepository repository) {
        this.repository = repository;
    }

    public Premium create(Premium premium) {
        List<String> problems = validate(premium);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(premium);
    }

    public List<String> validate(Premium premium) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(premium)) {
            problems.add("PREMIU_01");
        }
        if (rule2Score(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Amount(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4Attempts(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5RatePercent(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Priority(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7LimitAmount(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8Term(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9FeeAmount(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10Score(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11Amount(premium)) {
            problems.add("PREMIU_11");
        }
        if (rule12Attempts(premium)) {
            problems.add("PREMIU_12");
        }
        if (rule13RatePercent(premium)) {
            problems.add("PREMIU_13");
        }
        if (rule14Priority(premium)) {
            problems.add("PREMIU_14");
        }
        if (rule15LimitAmount(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16Term(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17FeeAmount(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18Score(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19Amount(premium)) {
            problems.add("PREMIU_19");
        }
        if (rule20Attempts(premium)) {
            problems.add("PREMIU_20");
        }
        if (rule21RatePercent(premium)) {
            problems.add("PREMIU_21");
        }
        if (rule22Priority(premium)) {
            problems.add("PREMIU_22");
        }
        return problems;
    }

    /** PREMIU_01: feeAmount > 500. */
    boolean rule1FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_02: score > 17. */
    boolean rule2Score(Premium premium) {
        return premium.getScore() > 17;
    }

    /** PREMIU_03: amount < 5000. */
    boolean rule3Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_04: attempts < 6. */
    boolean rule4Attempts(Premium premium) {
        return premium.getAttempts() < 6;
    }

    /** PREMIU_05: ratePercent < 11.4. */
    boolean rule5RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("11.4")) < 0;
    }

    /** PREMIU_06: priority < 19. */
    boolean rule6Priority(Premium premium) {
        return premium.getPriority() < 19;
    }

    /** PREMIU_07: limitAmount > 25000. */
    boolean rule7LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_08: term > 33. */
    boolean rule8Term(Premium premium) {
        return premium.getTerm() > 33;
    }

    /** PREMIU_09: feeAmount < 25000. */
    boolean rule9FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_10: score < 28. */
    boolean rule10Score(Premium premium) {
        return premium.getScore() < 28;
    }

    /** PREMIU_11: amount > 500. */
    boolean rule11Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_12: attempts >= 31. */
    boolean rule12Attempts(Premium premium) {
        return premium.getAttempts() >= 31;
    }

    /** PREMIU_13: ratePercent >= 20.75. */
    boolean rule13RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("20.75")) >= 0;
    }

    /** PREMIU_14: priority < 39. */
    boolean rule14Priority(Premium premium) {
        return premium.getPriority() < 39;
    }

    /** PREMIU_15: limitAmount < 250. */
    boolean rule15LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_16: term > 17. */
    boolean rule16Term(Premium premium) {
        return premium.getTerm() > 17;
    }

    /** PREMIU_17: feeAmount >= 250. */
    boolean rule17FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_18: score < 34. */
    boolean rule18Score(Premium premium) {
        return premium.getScore() < 34;
    }

    /** PREMIU_19: amount < 250. */
    boolean rule19Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_20: attempts >= 20. */
    boolean rule20Attempts(Premium premium) {
        return premium.getAttempts() >= 20;
    }

    /** PREMIU_21: ratePercent > 9.57. */
    boolean rule21RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("9.57")) > 0;
    }

    /** PREMIU_22: priority > 24. */
    boolean rule22Priority(Premium premium) {
        return premium.getPriority() > 24;
    }
}
