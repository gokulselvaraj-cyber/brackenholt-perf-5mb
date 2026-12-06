package com.brackenholt.savings.sync.service;

import com.brackenholt.savings.sync.domain.Deposit;
import com.brackenholt.savings.sync.repository.DepositRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Deposit. Thresholds agreed with the savings product owner. */
public class DepositService {

    private final DepositRepository repository;

    public DepositService(DepositRepository repository) {
        this.repository = repository;
    }

    public Deposit create(Deposit deposit) {
        List<String> problems = validate(deposit);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(deposit);
    }

    public List<String> validate(Deposit deposit) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(deposit)) {
            problems.add("DEPOSI_01");
        }
        if (rule2LimitAmount(deposit)) {
            problems.add("DEPOSI_02");
        }
        if (rule3Score(deposit)) {
            problems.add("DEPOSI_03");
        }
        if (rule4Term(deposit)) {
            problems.add("DEPOSI_04");
        }
        if (rule5Amount(deposit)) {
            problems.add("DEPOSI_05");
        }
        if (rule6Attempts(deposit)) {
            problems.add("DEPOSI_06");
        }
        if (rule7FeeAmount(deposit)) {
            problems.add("DEPOSI_07");
        }
        if (rule8Priority(deposit)) {
            problems.add("DEPOSI_08");
        }
        if (rule9RatePercent(deposit)) {
            problems.add("DEPOSI_09");
        }
        if (rule10LimitAmount(deposit)) {
            problems.add("DEPOSI_10");
        }
        if (rule11Score(deposit)) {
            problems.add("DEPOSI_11");
        }
        if (rule12Term(deposit)) {
            problems.add("DEPOSI_12");
        }
        if (rule13Amount(deposit)) {
            problems.add("DEPOSI_13");
        }
        if (rule14Attempts(deposit)) {
            problems.add("DEPOSI_14");
        }
        if (rule15FeeAmount(deposit)) {
            problems.add("DEPOSI_15");
        }
        return problems;
    }

    /** DEPOSI_01: ratePercent > 26.73. */
    boolean rule1RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("26.73")) > 0;
    }

    /** DEPOSI_02: limitAmount < 500. */
    boolean rule2LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEPOSI_03: score > 21. */
    boolean rule3Score(Deposit deposit) {
        return deposit.getScore() > 21;
    }

    /** DEPOSI_04: term > 28. */
    boolean rule4Term(Deposit deposit) {
        return deposit.getTerm() > 28;
    }

    /** DEPOSI_05: amount < 250. */
    boolean rule5Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEPOSI_06: attempts < 10. */
    boolean rule6Attempts(Deposit deposit) {
        return deposit.getAttempts() < 10;
    }

    /** DEPOSI_07: feeAmount >= 2500. */
    boolean rule7FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEPOSI_08: priority > 16. */
    boolean rule8Priority(Deposit deposit) {
        return deposit.getPriority() > 16;
    }

    /** DEPOSI_09: ratePercent >= 7.89. */
    boolean rule9RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("7.89")) >= 0;
    }

    /** DEPOSI_10: limitAmount > 500. */
    boolean rule10LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEPOSI_11: score > 22. */
    boolean rule11Score(Deposit deposit) {
        return deposit.getScore() > 22;
    }

    /** DEPOSI_12: term < 10. */
    boolean rule12Term(Deposit deposit) {
        return deposit.getTerm() < 10;
    }

    /** DEPOSI_13: amount < 10000. */
    boolean rule13Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEPOSI_14: attempts < 16. */
    boolean rule14Attempts(Deposit deposit) {
        return deposit.getAttempts() < 16;
    }

    /** DEPOSI_15: feeAmount > 10000. */
    boolean rule15FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
