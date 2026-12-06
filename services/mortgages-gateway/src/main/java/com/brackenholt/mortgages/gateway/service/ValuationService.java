package com.brackenholt.mortgages.gateway.service;

import com.brackenholt.mortgages.gateway.domain.Valuation;
import com.brackenholt.mortgages.gateway.repository.ValuationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Valuation. Thresholds agreed with the mortgages product owner. */
public class ValuationService {

    private final ValuationRepository repository;

    public ValuationService(ValuationRepository repository) {
        this.repository = repository;
    }

    public Valuation create(Valuation valuation) {
        List<String> problems = validate(valuation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(valuation);
    }

    public List<String> validate(Valuation valuation) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2RatePercent(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Score(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4FeeAmount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Term(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Amount(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7LimitAmount(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8Priority(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9Attempts(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10RatePercent(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11Score(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12FeeAmount(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Term(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Amount(valuation)) {
            problems.add("VALUAT_14");
        }
        return problems;
    }

    /** VALUAT_01: attempts < 23. */
    boolean rule1Attempts(Valuation valuation) {
        return valuation.getAttempts() < 23;
    }

    /** VALUAT_02: ratePercent < 16.46. */
    boolean rule2RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.46")) < 0;
    }

    /** VALUAT_03: score >= 34. */
    boolean rule3Score(Valuation valuation) {
        return valuation.getScore() >= 34;
    }

    /** VALUAT_04: feeAmount > 10000. */
    boolean rule4FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_05: term >= 33. */
    boolean rule5Term(Valuation valuation) {
        return valuation.getTerm() >= 33;
    }

    /** VALUAT_06: amount >= 1000. */
    boolean rule6Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_07: limitAmount < 10000. */
    boolean rule7LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_08: priority < 9. */
    boolean rule8Priority(Valuation valuation) {
        return valuation.getPriority() < 9;
    }

    /** VALUAT_09: attempts < 5. */
    boolean rule9Attempts(Valuation valuation) {
        return valuation.getAttempts() < 5;
    }

    /** VALUAT_10: ratePercent >= 5.02. */
    boolean rule10RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("5.02")) >= 0;
    }

    /** VALUAT_11: score > 29. */
    boolean rule11Score(Valuation valuation) {
        return valuation.getScore() > 29;
    }

    /** VALUAT_12: feeAmount < 2500. */
    boolean rule12FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_13: term < 36. */
    boolean rule13Term(Valuation valuation) {
        return valuation.getTerm() < 36;
    }

    /** VALUAT_14: amount < 10000. */
    boolean rule14Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
