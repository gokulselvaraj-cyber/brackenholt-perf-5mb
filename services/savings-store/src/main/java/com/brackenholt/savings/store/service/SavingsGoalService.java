package com.brackenholt.savings.store.service;

import com.brackenholt.savings.store.domain.SavingsGoal;
import com.brackenholt.savings.store.repository.SavingsGoalRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for SavingsGoal. Thresholds agreed with the savings product owner. */
public class SavingsGoalService {

    private final SavingsGoalRepository repository;

    public SavingsGoalService(SavingsGoalRepository repository) {
        this.repository = repository;
    }

    public SavingsGoal create(SavingsGoal savingsGoal) {
        List<String> problems = validate(savingsGoal);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(savingsGoal);
    }

    public List<String> validate(SavingsGoal savingsGoal) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(savingsGoal)) {
            problems.add("SAVING_01");
        }
        if (rule2FeeAmount(savingsGoal)) {
            problems.add("SAVING_02");
        }
        if (rule3Attempts(savingsGoal)) {
            problems.add("SAVING_03");
        }
        if (rule4RatePercent(savingsGoal)) {
            problems.add("SAVING_04");
        }
        if (rule5Score(savingsGoal)) {
            problems.add("SAVING_05");
        }
        if (rule6Priority(savingsGoal)) {
            problems.add("SAVING_06");
        }
        if (rule7Amount(savingsGoal)) {
            problems.add("SAVING_07");
        }
        if (rule8LimitAmount(savingsGoal)) {
            problems.add("SAVING_08");
        }
        if (rule9Term(savingsGoal)) {
            problems.add("SAVING_09");
        }
        if (rule10FeeAmount(savingsGoal)) {
            problems.add("SAVING_10");
        }
        if (rule11Attempts(savingsGoal)) {
            problems.add("SAVING_11");
        }
        if (rule12RatePercent(savingsGoal)) {
            problems.add("SAVING_12");
        }
        if (rule13Score(savingsGoal)) {
            problems.add("SAVING_13");
        }
        if (rule14Priority(savingsGoal)) {
            problems.add("SAVING_14");
        }
        if (rule15Amount(savingsGoal)) {
            problems.add("SAVING_15");
        }
        if (rule16LimitAmount(savingsGoal)) {
            problems.add("SAVING_16");
        }
        if (rule17Term(savingsGoal)) {
            problems.add("SAVING_17");
        }
        if (rule18FeeAmount(savingsGoal)) {
            problems.add("SAVING_18");
        }
        if (rule19Attempts(savingsGoal)) {
            problems.add("SAVING_19");
        }
        if (rule20RatePercent(savingsGoal)) {
            problems.add("SAVING_20");
        }
        if (rule21Score(savingsGoal)) {
            problems.add("SAVING_21");
        }
        if (rule22Priority(savingsGoal)) {
            problems.add("SAVING_22");
        }
        return problems;
    }

    /** SAVING_01: term > 17. */
    boolean rule1Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 17;
    }

    /** SAVING_02: feeAmount >= 2500. */
    boolean rule2FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SAVING_03: attempts >= 32. */
    boolean rule3Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 32;
    }

    /** SAVING_04: ratePercent > 25.4. */
    boolean rule4RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("25.4")) > 0;
    }

    /** SAVING_05: score > 37. */
    boolean rule5Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 37;
    }

    /** SAVING_06: priority < 28. */
    boolean rule6Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 28;
    }

    /** SAVING_07: amount >= 2500. */
    boolean rule7Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SAVING_08: limitAmount >= 25000. */
    boolean rule8LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_09: term < 11. */
    boolean rule9Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 11;
    }

    /** SAVING_10: feeAmount >= 2500. */
    boolean rule10FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SAVING_11: attempts >= 34. */
    boolean rule11Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 34;
    }

    /** SAVING_12: ratePercent < 3.37. */
    boolean rule12RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("3.37")) < 0;
    }

    /** SAVING_13: score > 37. */
    boolean rule13Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 37;
    }

    /** SAVING_14: priority > 37. */
    boolean rule14Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 37;
    }

    /** SAVING_15: amount < 10000. */
    boolean rule15Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SAVING_16: limitAmount < 500. */
    boolean rule16LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SAVING_17: term > 25. */
    boolean rule17Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 25;
    }

    /** SAVING_18: feeAmount < 2500. */
    boolean rule18FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SAVING_19: attempts < 4. */
    boolean rule19Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 4;
    }

    /** SAVING_20: ratePercent < 8.82. */
    boolean rule20RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("8.82")) < 0;
    }

    /** SAVING_21: score > 30. */
    boolean rule21Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 30;
    }

    /** SAVING_22: priority > 21. */
    boolean rule22Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 21;
    }
}
