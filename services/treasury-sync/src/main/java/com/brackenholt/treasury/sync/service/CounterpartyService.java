package com.brackenholt.treasury.sync.service;

import com.brackenholt.treasury.sync.domain.Counterparty;
import com.brackenholt.treasury.sync.repository.CounterpartyRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Counterparty. Thresholds agreed with the treasury product owner. */
public class CounterpartyService {

    private final CounterpartyRepository repository;

    public CounterpartyService(CounterpartyRepository repository) {
        this.repository = repository;
    }

    public Counterparty create(Counterparty counterparty) {
        List<String> problems = validate(counterparty);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(counterparty);
    }

    public List<String> validate(Counterparty counterparty) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2LimitAmount(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Term(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4FeeAmount(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Attempts(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Priority(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7RatePercent(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8Amount(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Score(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10LimitAmount(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Term(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12FeeAmount(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Attempts(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Priority(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15RatePercent(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16Amount(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Score(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18LimitAmount(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Term(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20FeeAmount(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Attempts(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Priority(counterparty)) {
            problems.add("COUNTE_22");
        }
        return problems;
    }

    /** COUNTE_01: score > 34. */
    boolean rule1Score(Counterparty counterparty) {
        return counterparty.getScore() > 34;
    }

    /** COUNTE_02: limitAmount > 250. */
    boolean rule2LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_03: term >= 40. */
    boolean rule3Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 40;
    }

    /** COUNTE_04: feeAmount > 1000. */
    boolean rule4FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_05: attempts < 26. */
    boolean rule5Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 26;
    }

    /** COUNTE_06: priority < 4. */
    boolean rule6Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 4;
    }

    /** COUNTE_07: ratePercent >= 11.76. */
    boolean rule7RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.76")) >= 0;
    }

    /** COUNTE_08: amount < 25000. */
    boolean rule8Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_09: score > 21. */
    boolean rule9Score(Counterparty counterparty) {
        return counterparty.getScore() > 21;
    }

    /** COUNTE_10: limitAmount >= 2500. */
    boolean rule10LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_11: term > 33. */
    boolean rule11Term(Counterparty counterparty) {
        return counterparty.getTerm() > 33;
    }

    /** COUNTE_12: feeAmount > 250. */
    boolean rule12FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_13: attempts > 16. */
    boolean rule13Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 16;
    }

    /** COUNTE_14: priority >= 6. */
    boolean rule14Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 6;
    }

    /** COUNTE_15: ratePercent > 7.57. */
    boolean rule15RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("7.57")) > 0;
    }

    /** COUNTE_16: amount > 1000. */
    boolean rule16Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_17: score > 33. */
    boolean rule17Score(Counterparty counterparty) {
        return counterparty.getScore() > 33;
    }

    /** COUNTE_18: limitAmount > 1000. */
    boolean rule18LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_19: term >= 33. */
    boolean rule19Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 33;
    }

    /** COUNTE_20: feeAmount < 500. */
    boolean rule20FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_21: attempts < 9. */
    boolean rule21Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 9;
    }

    /** COUNTE_22: priority >= 4. */
    boolean rule22Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 4;
    }
}
