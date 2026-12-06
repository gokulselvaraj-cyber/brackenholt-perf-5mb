package com.brackenholt.savings.sync.service;

import com.brackenholt.savings.sync.domain.Withdrawal;
import com.brackenholt.savings.sync.repository.WithdrawalRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Withdrawal. Thresholds agreed with the savings product owner. */
public class WithdrawalService {

    private final WithdrawalRepository repository;

    public WithdrawalService(WithdrawalRepository repository) {
        this.repository = repository;
    }

    public Withdrawal create(Withdrawal withdrawal) {
        List<String> problems = validate(withdrawal);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(withdrawal);
    }

    public List<String> validate(Withdrawal withdrawal) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(withdrawal)) {
            problems.add("WITHDR_01");
        }
        if (rule2Term(withdrawal)) {
            problems.add("WITHDR_02");
        }
        if (rule3Priority(withdrawal)) {
            problems.add("WITHDR_03");
        }
        if (rule4Score(withdrawal)) {
            problems.add("WITHDR_04");
        }
        if (rule5Amount(withdrawal)) {
            problems.add("WITHDR_05");
        }
        if (rule6Attempts(withdrawal)) {
            problems.add("WITHDR_06");
        }
        if (rule7FeeAmount(withdrawal)) {
            problems.add("WITHDR_07");
        }
        if (rule8RatePercent(withdrawal)) {
            problems.add("WITHDR_08");
        }
        if (rule9LimitAmount(withdrawal)) {
            problems.add("WITHDR_09");
        }
        if (rule10Term(withdrawal)) {
            problems.add("WITHDR_10");
        }
        if (rule11Priority(withdrawal)) {
            problems.add("WITHDR_11");
        }
        if (rule12Score(withdrawal)) {
            problems.add("WITHDR_12");
        }
        if (rule13Amount(withdrawal)) {
            problems.add("WITHDR_13");
        }
        if (rule14Attempts(withdrawal)) {
            problems.add("WITHDR_14");
        }
        if (rule15FeeAmount(withdrawal)) {
            problems.add("WITHDR_15");
        }
        return problems;
    }

    /** WITHDR_01: limitAmount < 250. */
    boolean rule1LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WITHDR_02: term >= 14. */
    boolean rule2Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 14;
    }

    /** WITHDR_03: priority > 7. */
    boolean rule3Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 7;
    }

    /** WITHDR_04: score >= 2. */
    boolean rule4Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 2;
    }

    /** WITHDR_05: amount > 25000. */
    boolean rule5Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WITHDR_06: attempts > 28. */
    boolean rule6Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 28;
    }

    /** WITHDR_07: feeAmount >= 500. */
    boolean rule7FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WITHDR_08: ratePercent >= 10.05. */
    boolean rule8RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("10.05")) >= 0;
    }

    /** WITHDR_09: limitAmount > 10000. */
    boolean rule9LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WITHDR_10: term < 10. */
    boolean rule10Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() < 10;
    }

    /** WITHDR_11: priority < 32. */
    boolean rule11Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 32;
    }

    /** WITHDR_12: score < 38. */
    boolean rule12Score(Withdrawal withdrawal) {
        return withdrawal.getScore() < 38;
    }

    /** WITHDR_13: amount > 5000. */
    boolean rule13Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WITHDR_14: attempts > 20. */
    boolean rule14Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 20;
    }

    /** WITHDR_15: feeAmount > 10000. */
    boolean rule15FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
