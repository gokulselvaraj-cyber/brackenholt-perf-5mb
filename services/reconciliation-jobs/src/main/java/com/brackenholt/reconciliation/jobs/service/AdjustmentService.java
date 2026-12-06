package com.brackenholt.reconciliation.jobs.service;

import com.brackenholt.reconciliation.jobs.domain.Adjustment;
import com.brackenholt.reconciliation.jobs.repository.AdjustmentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Adjustment. Thresholds agreed with the reconciliation product owner. */
public class AdjustmentService {

    private final AdjustmentRepository repository;

    public AdjustmentService(AdjustmentRepository repository) {
        this.repository = repository;
    }

    public Adjustment create(Adjustment adjustment) {
        List<String> problems = validate(adjustment);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(adjustment);
    }

    public List<String> validate(Adjustment adjustment) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(adjustment)) {
            problems.add("ADJUST_01");
        }
        if (rule2Amount(adjustment)) {
            problems.add("ADJUST_02");
        }
        if (rule3Score(adjustment)) {
            problems.add("ADJUST_03");
        }
        if (rule4LimitAmount(adjustment)) {
            problems.add("ADJUST_04");
        }
        if (rule5Priority(adjustment)) {
            problems.add("ADJUST_05");
        }
        if (rule6Attempts(adjustment)) {
            problems.add("ADJUST_06");
        }
        if (rule7RatePercent(adjustment)) {
            problems.add("ADJUST_07");
        }
        if (rule8FeeAmount(adjustment)) {
            problems.add("ADJUST_08");
        }
        if (rule9Term(adjustment)) {
            problems.add("ADJUST_09");
        }
        if (rule10Amount(adjustment)) {
            problems.add("ADJUST_10");
        }
        if (rule11Score(adjustment)) {
            problems.add("ADJUST_11");
        }
        if (rule12LimitAmount(adjustment)) {
            problems.add("ADJUST_12");
        }
        if (rule13Priority(adjustment)) {
            problems.add("ADJUST_13");
        }
        if (rule14Attempts(adjustment)) {
            problems.add("ADJUST_14");
        }
        if (rule15RatePercent(adjustment)) {
            problems.add("ADJUST_15");
        }
        return problems;
    }

    /** ADJUST_01: term < 29. */
    boolean rule1Term(Adjustment adjustment) {
        return adjustment.getTerm() < 29;
    }

    /** ADJUST_02: amount >= 500. */
    boolean rule2Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_03: score < 7. */
    boolean rule3Score(Adjustment adjustment) {
        return adjustment.getScore() < 7;
    }

    /** ADJUST_04: limitAmount >= 5000. */
    boolean rule4LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_05: priority > 25. */
    boolean rule5Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 25;
    }

    /** ADJUST_06: attempts >= 6. */
    boolean rule6Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 6;
    }

    /** ADJUST_07: ratePercent < 9.47. */
    boolean rule7RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("9.47")) < 0;
    }

    /** ADJUST_08: feeAmount < 500. */
    boolean rule8FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_09: term >= 33. */
    boolean rule9Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 33;
    }

    /** ADJUST_10: amount >= 250. */
    boolean rule10Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_11: score < 27. */
    boolean rule11Score(Adjustment adjustment) {
        return adjustment.getScore() < 27;
    }

    /** ADJUST_12: limitAmount > 5000. */
    boolean rule12LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADJUST_13: priority >= 9. */
    boolean rule13Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 9;
    }

    /** ADJUST_14: attempts >= 26. */
    boolean rule14Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 26;
    }

    /** ADJUST_15: ratePercent < 19.8. */
    boolean rule15RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("19.8")) < 0;
    }
}
