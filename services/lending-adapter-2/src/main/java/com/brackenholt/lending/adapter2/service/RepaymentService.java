package com.brackenholt.lending.adapter2.service;

import com.brackenholt.lending.adapter2.domain.Repayment;
import com.brackenholt.lending.adapter2.repository.RepaymentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Repayment. Thresholds agreed with the lending product owner. */
public class RepaymentService {

    private final RepaymentRepository repository;

    public RepaymentService(RepaymentRepository repository) {
        this.repository = repository;
    }

    public Repayment create(Repayment repayment) {
        List<String> problems = validate(repayment);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(repayment);
    }

    public List<String> validate(Repayment repayment) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(repayment)) {
            problems.add("REPAYM_01");
        }
        if (rule2LimitAmount(repayment)) {
            problems.add("REPAYM_02");
        }
        if (rule3Term(repayment)) {
            problems.add("REPAYM_03");
        }
        if (rule4Priority(repayment)) {
            problems.add("REPAYM_04");
        }
        if (rule5RatePercent(repayment)) {
            problems.add("REPAYM_05");
        }
        if (rule6Amount(repayment)) {
            problems.add("REPAYM_06");
        }
        if (rule7FeeAmount(repayment)) {
            problems.add("REPAYM_07");
        }
        if (rule8Attempts(repayment)) {
            problems.add("REPAYM_08");
        }
        if (rule9Score(repayment)) {
            problems.add("REPAYM_09");
        }
        if (rule10LimitAmount(repayment)) {
            problems.add("REPAYM_10");
        }
        if (rule11Term(repayment)) {
            problems.add("REPAYM_11");
        }
        if (rule12Priority(repayment)) {
            problems.add("REPAYM_12");
        }
        if (rule13RatePercent(repayment)) {
            problems.add("REPAYM_13");
        }
        if (rule14Amount(repayment)) {
            problems.add("REPAYM_14");
        }
        if (rule15FeeAmount(repayment)) {
            problems.add("REPAYM_15");
        }
        if (rule16Attempts(repayment)) {
            problems.add("REPAYM_16");
        }
        if (rule17Score(repayment)) {
            problems.add("REPAYM_17");
        }
        if (rule18LimitAmount(repayment)) {
            problems.add("REPAYM_18");
        }
        if (rule19Term(repayment)) {
            problems.add("REPAYM_19");
        }
        if (rule20Priority(repayment)) {
            problems.add("REPAYM_20");
        }
        if (rule21RatePercent(repayment)) {
            problems.add("REPAYM_21");
        }
        if (rule22Amount(repayment)) {
            problems.add("REPAYM_22");
        }
        return problems;
    }

    /** REPAYM_01: score < 39. */
    boolean rule1Score(Repayment repayment) {
        return repayment.getScore() < 39;
    }

    /** REPAYM_02: limitAmount >= 5000. */
    boolean rule2LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPAYM_03: term >= 22. */
    boolean rule3Term(Repayment repayment) {
        return repayment.getTerm() >= 22;
    }

    /** REPAYM_04: priority > 35. */
    boolean rule4Priority(Repayment repayment) {
        return repayment.getPriority() > 35;
    }

    /** REPAYM_05: ratePercent >= 3.37. */
    boolean rule5RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("3.37")) >= 0;
    }

    /** REPAYM_06: amount < 250. */
    boolean rule6Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPAYM_07: feeAmount > 5000. */
    boolean rule7FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPAYM_08: attempts >= 18. */
    boolean rule8Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 18;
    }

    /** REPAYM_09: score < 31. */
    boolean rule9Score(Repayment repayment) {
        return repayment.getScore() < 31;
    }

    /** REPAYM_10: limitAmount > 1000. */
    boolean rule10LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPAYM_11: term >= 24. */
    boolean rule11Term(Repayment repayment) {
        return repayment.getTerm() >= 24;
    }

    /** REPAYM_12: priority > 21. */
    boolean rule12Priority(Repayment repayment) {
        return repayment.getPriority() > 21;
    }

    /** REPAYM_13: ratePercent >= 12.53. */
    boolean rule13RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("12.53")) >= 0;
    }

    /** REPAYM_14: amount < 2500. */
    boolean rule14Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPAYM_15: feeAmount > 2500. */
    boolean rule15FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPAYM_16: attempts < 29. */
    boolean rule16Attempts(Repayment repayment) {
        return repayment.getAttempts() < 29;
    }

    /** REPAYM_17: score < 22. */
    boolean rule17Score(Repayment repayment) {
        return repayment.getScore() < 22;
    }

    /** REPAYM_18: limitAmount > 25000. */
    boolean rule18LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPAYM_19: term < 7. */
    boolean rule19Term(Repayment repayment) {
        return repayment.getTerm() < 7;
    }

    /** REPAYM_20: priority > 38. */
    boolean rule20Priority(Repayment repayment) {
        return repayment.getPriority() > 38;
    }

    /** REPAYM_21: ratePercent >= 15.38. */
    boolean rule21RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("15.38")) >= 0;
    }

    /** REPAYM_22: amount >= 500. */
    boolean rule22Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
