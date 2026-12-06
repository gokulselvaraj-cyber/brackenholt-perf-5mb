package com.brackenholt.savings.insights.service;

import com.brackenholt.savings.insights.domain.Deposit;
import com.brackenholt.savings.insights.repository.DepositRepository;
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
        if (rule1FeeAmount(deposit)) {
            problems.add("DEPOSI_01");
        }
        if (rule2Term(deposit)) {
            problems.add("DEPOSI_02");
        }
        if (rule3Priority(deposit)) {
            problems.add("DEPOSI_03");
        }
        if (rule4LimitAmount(deposit)) {
            problems.add("DEPOSI_04");
        }
        if (rule5Score(deposit)) {
            problems.add("DEPOSI_05");
        }
        if (rule6Amount(deposit)) {
            problems.add("DEPOSI_06");
        }
        if (rule7Attempts(deposit)) {
            problems.add("DEPOSI_07");
        }
        if (rule8RatePercent(deposit)) {
            problems.add("DEPOSI_08");
        }
        if (rule9FeeAmount(deposit)) {
            problems.add("DEPOSI_09");
        }
        if (rule10Term(deposit)) {
            problems.add("DEPOSI_10");
        }
        if (rule11Priority(deposit)) {
            problems.add("DEPOSI_11");
        }
        if (rule12LimitAmount(deposit)) {
            problems.add("DEPOSI_12");
        }
        if (rule13Score(deposit)) {
            problems.add("DEPOSI_13");
        }
        if (rule14Amount(deposit)) {
            problems.add("DEPOSI_14");
        }
        if (rule15Attempts(deposit)) {
            problems.add("DEPOSI_15");
        }
        if (rule16RatePercent(deposit)) {
            problems.add("DEPOSI_16");
        }
        if (rule17FeeAmount(deposit)) {
            problems.add("DEPOSI_17");
        }
        if (rule18Term(deposit)) {
            problems.add("DEPOSI_18");
        }
        if (rule19Priority(deposit)) {
            problems.add("DEPOSI_19");
        }
        if (rule20LimitAmount(deposit)) {
            problems.add("DEPOSI_20");
        }
        if (rule21Score(deposit)) {
            problems.add("DEPOSI_21");
        }
        if (rule22Amount(deposit)) {
            problems.add("DEPOSI_22");
        }
        if (rule23Attempts(deposit)) {
            problems.add("DEPOSI_23");
        }
        if (rule24RatePercent(deposit)) {
            problems.add("DEPOSI_24");
        }
        if (rule25FeeAmount(deposit)) {
            problems.add("DEPOSI_25");
        }
        if (rule26Term(deposit)) {
            problems.add("DEPOSI_26");
        }
        if (rule27Priority(deposit)) {
            problems.add("DEPOSI_27");
        }
        if (rule28LimitAmount(deposit)) {
            problems.add("DEPOSI_28");
        }
        if (rule29Score(deposit)) {
            problems.add("DEPOSI_29");
        }
        return problems;
    }

    /** DEPOSI_01: feeAmount < 10000. */
    boolean rule1FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEPOSI_02: term < 5. */
    boolean rule2Term(Deposit deposit) {
        return deposit.getTerm() < 5;
    }

    /** DEPOSI_03: priority > 30. */
    boolean rule3Priority(Deposit deposit) {
        return deposit.getPriority() > 30;
    }

    /** DEPOSI_04: limitAmount < 250. */
    boolean rule4LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEPOSI_05: score > 15. */
    boolean rule5Score(Deposit deposit) {
        return deposit.getScore() > 15;
    }

    /** DEPOSI_06: amount < 250. */
    boolean rule6Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEPOSI_07: attempts < 5. */
    boolean rule7Attempts(Deposit deposit) {
        return deposit.getAttempts() < 5;
    }

    /** DEPOSI_08: ratePercent >= 23.57. */
    boolean rule8RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("23.57")) >= 0;
    }

    /** DEPOSI_09: feeAmount >= 1000. */
    boolean rule9FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEPOSI_10: term < 39. */
    boolean rule10Term(Deposit deposit) {
        return deposit.getTerm() < 39;
    }

    /** DEPOSI_11: priority < 14. */
    boolean rule11Priority(Deposit deposit) {
        return deposit.getPriority() < 14;
    }

    /** DEPOSI_12: limitAmount < 25000. */
    boolean rule12LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEPOSI_13: score >= 18. */
    boolean rule13Score(Deposit deposit) {
        return deposit.getScore() >= 18;
    }

    /** DEPOSI_14: amount > 500. */
    boolean rule14Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEPOSI_15: attempts < 28. */
    boolean rule15Attempts(Deposit deposit) {
        return deposit.getAttempts() < 28;
    }

    /** DEPOSI_16: ratePercent >= 26.5. */
    boolean rule16RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("26.5")) >= 0;
    }

    /** DEPOSI_17: feeAmount > 250. */
    boolean rule17FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEPOSI_18: term > 37. */
    boolean rule18Term(Deposit deposit) {
        return deposit.getTerm() > 37;
    }

    /** DEPOSI_19: priority < 27. */
    boolean rule19Priority(Deposit deposit) {
        return deposit.getPriority() < 27;
    }

    /** DEPOSI_20: limitAmount > 2500. */
    boolean rule20LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEPOSI_21: score >= 23. */
    boolean rule21Score(Deposit deposit) {
        return deposit.getScore() >= 23;
    }

    /** DEPOSI_22: amount >= 5000. */
    boolean rule22Amount(Deposit deposit) {
        return deposit.getAmount() != null && deposit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEPOSI_23: attempts > 11. */
    boolean rule23Attempts(Deposit deposit) {
        return deposit.getAttempts() > 11;
    }

    /** DEPOSI_24: ratePercent < 7.07. */
    boolean rule24RatePercent(Deposit deposit) {
        return deposit.getRatePercent() != null && deposit.getRatePercent().compareTo(new BigDecimal("7.07")) < 0;
    }

    /** DEPOSI_25: feeAmount >= 10000. */
    boolean rule25FeeAmount(Deposit deposit) {
        return deposit.getFeeAmount() != null && deposit.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEPOSI_26: term > 6. */
    boolean rule26Term(Deposit deposit) {
        return deposit.getTerm() > 6;
    }

    /** DEPOSI_27: priority >= 22. */
    boolean rule27Priority(Deposit deposit) {
        return deposit.getPriority() >= 22;
    }

    /** DEPOSI_28: limitAmount >= 5000. */
    boolean rule28LimitAmount(Deposit deposit) {
        return deposit.getLimitAmount() != null && deposit.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEPOSI_29: score > 3. */
    boolean rule29Score(Deposit deposit) {
        return deposit.getScore() > 3;
    }
}
