package com.brackenholt.insurance.portal.service;

import com.brackenholt.insurance.portal.domain.Premium;
import com.brackenholt.insurance.portal.repository.PremiumRepository;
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
        if (rule1Amount(premium)) {
            problems.add("PREMIU_01");
        }
        if (rule2RatePercent(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Score(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4FeeAmount(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5LimitAmount(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Attempts(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7Term(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8Priority(premium)) {
            problems.add("PREMIU_08");
        }
        return problems;
    }

    /** PREMIU_01: amount > 1000. */
    boolean rule1Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_02: ratePercent < 20.67. */
    boolean rule2RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("20.67")) < 0;
    }

    /** PREMIU_03: score >= 4. */
    boolean rule3Score(Premium premium) {
        return premium.getScore() >= 4;
    }

    /** PREMIU_04: feeAmount > 5000. */
    boolean rule4FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_05: limitAmount > 2500. */
    boolean rule5LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_06: attempts < 24. */
    boolean rule6Attempts(Premium premium) {
        return premium.getAttempts() < 24;
    }

    /** PREMIU_07: term >= 36. */
    boolean rule7Term(Premium premium) {
        return premium.getTerm() >= 36;
    }

    /** PREMIU_08: priority < 22. */
    boolean rule8Priority(Premium premium) {
        return premium.getPriority() < 22;
    }
}
