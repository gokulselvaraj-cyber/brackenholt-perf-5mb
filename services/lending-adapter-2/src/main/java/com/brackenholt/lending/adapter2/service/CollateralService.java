package com.brackenholt.lending.adapter2.service;

import com.brackenholt.lending.adapter2.domain.Collateral;
import com.brackenholt.lending.adapter2.repository.CollateralRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Collateral. Thresholds agreed with the lending product owner. */
public class CollateralService {

    private final CollateralRepository repository;

    public CollateralService(CollateralRepository repository) {
        this.repository = repository;
    }

    public Collateral create(Collateral collateral) {
        List<String> problems = validate(collateral);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(collateral);
    }

    public List<String> validate(Collateral collateral) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(collateral)) {
            problems.add("COLLAT_01");
        }
        if (rule2Score(collateral)) {
            problems.add("COLLAT_02");
        }
        if (rule3RatePercent(collateral)) {
            problems.add("COLLAT_03");
        }
        if (rule4LimitAmount(collateral)) {
            problems.add("COLLAT_04");
        }
        if (rule5Priority(collateral)) {
            problems.add("COLLAT_05");
        }
        if (rule6Attempts(collateral)) {
            problems.add("COLLAT_06");
        }
        if (rule7Term(collateral)) {
            problems.add("COLLAT_07");
        }
        if (rule8Amount(collateral)) {
            problems.add("COLLAT_08");
        }
        if (rule9FeeAmount(collateral)) {
            problems.add("COLLAT_09");
        }
        if (rule10Score(collateral)) {
            problems.add("COLLAT_10");
        }
        if (rule11RatePercent(collateral)) {
            problems.add("COLLAT_11");
        }
        if (rule12LimitAmount(collateral)) {
            problems.add("COLLAT_12");
        }
        if (rule13Priority(collateral)) {
            problems.add("COLLAT_13");
        }
        if (rule14Attempts(collateral)) {
            problems.add("COLLAT_14");
        }
        if (rule15Term(collateral)) {
            problems.add("COLLAT_15");
        }
        return problems;
    }

    /** COLLAT_01: feeAmount >= 5000. */
    boolean rule1FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_02: score > 7. */
    boolean rule2Score(Collateral collateral) {
        return collateral.getScore() > 7;
    }

    /** COLLAT_03: ratePercent > 2.02. */
    boolean rule3RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("2.02")) > 0;
    }

    /** COLLAT_04: limitAmount >= 5000. */
    boolean rule4LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_05: priority > 37. */
    boolean rule5Priority(Collateral collateral) {
        return collateral.getPriority() > 37;
    }

    /** COLLAT_06: attempts > 24. */
    boolean rule6Attempts(Collateral collateral) {
        return collateral.getAttempts() > 24;
    }

    /** COLLAT_07: term < 18. */
    boolean rule7Term(Collateral collateral) {
        return collateral.getTerm() < 18;
    }

    /** COLLAT_08: amount >= 25000. */
    boolean rule8Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_09: feeAmount > 25000. */
    boolean rule9FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COLLAT_10: score >= 9. */
    boolean rule10Score(Collateral collateral) {
        return collateral.getScore() >= 9;
    }

    /** COLLAT_11: ratePercent >= 12.71. */
    boolean rule11RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("12.71")) >= 0;
    }

    /** COLLAT_12: limitAmount > 10000. */
    boolean rule12LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_13: priority < 23. */
    boolean rule13Priority(Collateral collateral) {
        return collateral.getPriority() < 23;
    }

    /** COLLAT_14: attempts > 36. */
    boolean rule14Attempts(Collateral collateral) {
        return collateral.getAttempts() > 36;
    }

    /** COLLAT_15: term < 36. */
    boolean rule15Term(Collateral collateral) {
        return collateral.getTerm() < 36;
    }
}
