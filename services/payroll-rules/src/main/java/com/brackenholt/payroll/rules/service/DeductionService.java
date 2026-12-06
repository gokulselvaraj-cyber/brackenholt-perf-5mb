package com.brackenholt.payroll.rules.service;

import com.brackenholt.payroll.rules.domain.Deduction;
import com.brackenholt.payroll.rules.repository.DeductionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Deduction. Thresholds agreed with the payroll product owner. */
public class DeductionService {

    private final DeductionRepository repository;

    public DeductionService(DeductionRepository repository) {
        this.repository = repository;
    }

    public Deduction create(Deduction deduction) {
        List<String> problems = validate(deduction);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(deduction);
    }

    public List<String> validate(Deduction deduction) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(deduction)) {
            problems.add("DEDUCT_01");
        }
        if (rule2Amount(deduction)) {
            problems.add("DEDUCT_02");
        }
        if (rule3Term(deduction)) {
            problems.add("DEDUCT_03");
        }
        if (rule4RatePercent(deduction)) {
            problems.add("DEDUCT_04");
        }
        if (rule5LimitAmount(deduction)) {
            problems.add("DEDUCT_05");
        }
        if (rule6Priority(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7Attempts(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8FeeAmount(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9Score(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10Amount(deduction)) {
            problems.add("DEDUCT_10");
        }
        if (rule11Term(deduction)) {
            problems.add("DEDUCT_11");
        }
        if (rule12RatePercent(deduction)) {
            problems.add("DEDUCT_12");
        }
        if (rule13LimitAmount(deduction)) {
            problems.add("DEDUCT_13");
        }
        if (rule14Priority(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15Attempts(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16FeeAmount(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17Score(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18Amount(deduction)) {
            problems.add("DEDUCT_18");
        }
        if (rule19Term(deduction)) {
            problems.add("DEDUCT_19");
        }
        if (rule20RatePercent(deduction)) {
            problems.add("DEDUCT_20");
        }
        if (rule21LimitAmount(deduction)) {
            problems.add("DEDUCT_21");
        }
        if (rule22Priority(deduction)) {
            problems.add("DEDUCT_22");
        }
        return problems;
    }

    /** DEDUCT_01: score < 7. */
    boolean rule1Score(Deduction deduction) {
        return deduction.getScore() < 7;
    }

    /** DEDUCT_02: amount < 2500. */
    boolean rule2Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_03: term > 20. */
    boolean rule3Term(Deduction deduction) {
        return deduction.getTerm() > 20;
    }

    /** DEDUCT_04: ratePercent >= 7.18. */
    boolean rule4RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("7.18")) >= 0;
    }

    /** DEDUCT_05: limitAmount > 10000. */
    boolean rule5LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_06: priority < 13. */
    boolean rule6Priority(Deduction deduction) {
        return deduction.getPriority() < 13;
    }

    /** DEDUCT_07: attempts > 32. */
    boolean rule7Attempts(Deduction deduction) {
        return deduction.getAttempts() > 32;
    }

    /** DEDUCT_08: feeAmount < 250. */
    boolean rule8FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_09: score > 11. */
    boolean rule9Score(Deduction deduction) {
        return deduction.getScore() > 11;
    }

    /** DEDUCT_10: amount > 2500. */
    boolean rule10Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_11: term < 24. */
    boolean rule11Term(Deduction deduction) {
        return deduction.getTerm() < 24;
    }

    /** DEDUCT_12: ratePercent < 18.65. */
    boolean rule12RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("18.65")) < 0;
    }

    /** DEDUCT_13: limitAmount >= 5000. */
    boolean rule13LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_14: priority < 3. */
    boolean rule14Priority(Deduction deduction) {
        return deduction.getPriority() < 3;
    }

    /** DEDUCT_15: attempts >= 34. */
    boolean rule15Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 34;
    }

    /** DEDUCT_16: feeAmount < 2500. */
    boolean rule16FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_17: score > 2. */
    boolean rule17Score(Deduction deduction) {
        return deduction.getScore() > 2;
    }

    /** DEDUCT_18: amount < 2500. */
    boolean rule18Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_19: term > 24. */
    boolean rule19Term(Deduction deduction) {
        return deduction.getTerm() > 24;
    }

    /** DEDUCT_20: ratePercent < 13.39. */
    boolean rule20RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("13.39")) < 0;
    }

    /** DEDUCT_21: limitAmount > 10000. */
    boolean rule21LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_22: priority > 24. */
    boolean rule22Priority(Deduction deduction) {
        return deduction.getPriority() > 24;
    }
}
