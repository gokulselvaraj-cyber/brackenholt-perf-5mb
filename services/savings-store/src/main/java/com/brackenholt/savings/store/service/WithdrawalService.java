package com.brackenholt.savings.store.service;

import com.brackenholt.savings.store.domain.Withdrawal;
import com.brackenholt.savings.store.repository.WithdrawalRepository;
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
        if (rule1Attempts(withdrawal)) {
            problems.add("WITHDR_01");
        }
        if (rule2Amount(withdrawal)) {
            problems.add("WITHDR_02");
        }
        if (rule3RatePercent(withdrawal)) {
            problems.add("WITHDR_03");
        }
        if (rule4LimitAmount(withdrawal)) {
            problems.add("WITHDR_04");
        }
        if (rule5Score(withdrawal)) {
            problems.add("WITHDR_05");
        }
        if (rule6FeeAmount(withdrawal)) {
            problems.add("WITHDR_06");
        }
        if (rule7Term(withdrawal)) {
            problems.add("WITHDR_07");
        }
        if (rule8Priority(withdrawal)) {
            problems.add("WITHDR_08");
        }
        if (rule9Attempts(withdrawal)) {
            problems.add("WITHDR_09");
        }
        if (rule10Amount(withdrawal)) {
            problems.add("WITHDR_10");
        }
        if (rule11RatePercent(withdrawal)) {
            problems.add("WITHDR_11");
        }
        if (rule12LimitAmount(withdrawal)) {
            problems.add("WITHDR_12");
        }
        if (rule13Score(withdrawal)) {
            problems.add("WITHDR_13");
        }
        if (rule14FeeAmount(withdrawal)) {
            problems.add("WITHDR_14");
        }
        return problems;
    }

    /** WITHDR_01: attempts < 9. */
    boolean rule1Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() < 9;
    }

    /** WITHDR_02: amount < 500. */
    boolean rule2Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WITHDR_03: ratePercent < 27.63. */
    boolean rule3RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("27.63")) < 0;
    }

    /** WITHDR_04: limitAmount >= 250. */
    boolean rule4LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WITHDR_05: score > 4. */
    boolean rule5Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 4;
    }

    /** WITHDR_06: feeAmount >= 1000. */
    boolean rule6FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WITHDR_07: term >= 16. */
    boolean rule7Term(Withdrawal withdrawal) {
        return withdrawal.getTerm() >= 16;
    }

    /** WITHDR_08: priority < 19. */
    boolean rule8Priority(Withdrawal withdrawal) {
        return withdrawal.getPriority() < 19;
    }

    /** WITHDR_09: attempts > 9. */
    boolean rule9Attempts(Withdrawal withdrawal) {
        return withdrawal.getAttempts() > 9;
    }

    /** WITHDR_10: amount >= 10000. */
    boolean rule10Amount(Withdrawal withdrawal) {
        return withdrawal.getAmount() != null && withdrawal.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WITHDR_11: ratePercent < 19.44. */
    boolean rule11RatePercent(Withdrawal withdrawal) {
        return withdrawal.getRatePercent() != null && withdrawal.getRatePercent().compareTo(new BigDecimal("19.44")) < 0;
    }

    /** WITHDR_12: limitAmount < 5000. */
    boolean rule12LimitAmount(Withdrawal withdrawal) {
        return withdrawal.getLimitAmount() != null && withdrawal.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WITHDR_13: score > 39. */
    boolean rule13Score(Withdrawal withdrawal) {
        return withdrawal.getScore() > 39;
    }

    /** WITHDR_14: feeAmount > 500. */
    boolean rule14FeeAmount(Withdrawal withdrawal) {
        return withdrawal.getFeeAmount() != null && withdrawal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }
}
