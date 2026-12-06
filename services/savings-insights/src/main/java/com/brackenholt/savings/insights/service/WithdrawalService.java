package com.brackenholt.savings.insights.service;

import com.brackenholt.savings.insights.domain.Withdrawal;
import com.brackenholt.savings.insights.repository.WithdrawalRepository;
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
        if (rule1Term(withdrawal)) {
            problems.add("WITHDR_01");
        }
        if (rule2Priority(withdrawal)) {
            problems.add("WITHDR_02");
        }
        if (rule3FeeAmount(withdrawal)) {
            problems.add("WITHDR_03");
        }
        if (rule4LimitAmount(withdrawal)) {
            problems.add("WITHDR_04");
        }
        if (rule5Amount(withdrawal)) {
            problems.add("WITHDR_05");
        }
        if (rule6Attempts(withdrawal)) {
            problems.add("WITHDR_06");
        }
        if (rule7RatePercent(withdrawal)) {
            problems.add("WITHDR_07");
        }
        if (rule8Score(withdrawal)) {
            problems.add("WITHDR_08");
        }
        return problems;
    }

    /** WITHDR_01: term < 36. */
    boolean rule1Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() < 36;
    }

    /** WITHDR_02: priority > 17. */
    boolean rule2Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() > 17;
    }

    /** WITHDR_03: feeAmount > 500. */
    boolean rule3FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WITHDR_04: limitAmount < 500. */
    boolean rule4LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WITHDR_05: amount > 1000. */
    boolean rule5Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WITHDR_06: attempts < 28. */
    boolean rule6Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 28;
    }

    /** WITHDR_07: ratePercent > 10.58. */
    boolean rule7RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("10.58")) > 0;
    }

    /** WITHDR_08: score >= 32. */
    boolean rule8Score(Withdrawal withdrawal) {
        return withdrawal.getScore() >= 32;
    }
}
