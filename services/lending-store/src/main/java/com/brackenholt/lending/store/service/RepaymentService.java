package com.brackenholt.lending.store.service;

import com.brackenholt.lending.store.domain.Repayment;
import com.brackenholt.lending.store.repository.RepaymentRepository;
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
        if (rule1RatePercent(repayment)) {
            problems.add("REPAYM_01");
        }
        if (rule2Term(repayment)) {
            problems.add("REPAYM_02");
        }
        if (rule3Score(repayment)) {
            problems.add("REPAYM_03");
        }
        if (rule4LimitAmount(repayment)) {
            problems.add("REPAYM_04");
        }
        if (rule5Attempts(repayment)) {
            problems.add("REPAYM_05");
        }
        if (rule6Amount(repayment)) {
            problems.add("REPAYM_06");
        }
        if (rule7FeeAmount(repayment)) {
            problems.add("REPAYM_07");
        }
        if (rule8Priority(repayment)) {
            problems.add("REPAYM_08");
        }
        if (rule9RatePercent(repayment)) {
            problems.add("REPAYM_09");
        }
        if (rule10Term(repayment)) {
            problems.add("REPAYM_10");
        }
        if (rule11Score(repayment)) {
            problems.add("REPAYM_11");
        }
        if (rule12LimitAmount(repayment)) {
            problems.add("REPAYM_12");
        }
        if (rule13Attempts(repayment)) {
            problems.add("REPAYM_13");
        }
        if (rule14Amount(repayment)) {
            problems.add("REPAYM_14");
        }
        return problems;
    }

    /** REPAYM_01: ratePercent > 29.68. */
    boolean rule1RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("29.68")) > 0;
    }

    /** REPAYM_02: term < 12. */
    boolean rule2Term(Repayment repayment) {
        return repayment.getTerm() < 12;
    }

    /** REPAYM_03: score < 9. */
    boolean rule3Score(Repayment repayment) {
        return repayment.getScore() < 9;
    }

    /** REPAYM_04: limitAmount < 1000. */
    boolean rule4LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPAYM_05: attempts > 14. */
    boolean rule5Attempts(Repayment repayment) {
        return repayment.getAttempts() > 14;
    }

    /** REPAYM_06: amount > 5000. */
    boolean rule6Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPAYM_07: feeAmount < 2500. */
    boolean rule7FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPAYM_08: priority >= 10. */
    boolean rule8Priority(Repayment repayment) {
        return repayment.getPriority() >= 10;
    }

    /** REPAYM_09: ratePercent < 19.99. */
    boolean rule9RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("19.99")) < 0;
    }

    /** REPAYM_10: term > 30. */
    boolean rule10Term(Repayment repayment) {
        return repayment.getTerm() > 30;
    }

    /** REPAYM_11: score < 38. */
    boolean rule11Score(Repayment repayment) {
        return repayment.getScore() < 38;
    }

    /** REPAYM_12: limitAmount >= 1000. */
    boolean rule12LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPAYM_13: attempts < 23. */
    boolean rule13Attempts(Repayment repayment) {
        return repayment.getAttempts() < 23;
    }

    /** REPAYM_14: amount >= 25000. */
    boolean rule14Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}
