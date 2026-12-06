package com.brackenholt.mortgages.admin.service;

import com.brackenholt.mortgages.admin.domain.Valuation;
import com.brackenholt.mortgages.admin.repository.ValuationRepository;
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
        if (rule1RatePercent(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2Term(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Priority(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4Amount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5LimitAmount(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Attempts(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Score(valuation)) {
            problems.add("VALUAT_07");
        }
        return problems;
    }

    /** VALUAT_01: ratePercent > 17.02. */
    boolean rule1RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("17.02")) > 0;
    }

    /** VALUAT_02: term < 24. */
    boolean rule2Term(Valuation valuation) {
        return valuation.getTerm() < 24;
    }

    /** VALUAT_03: priority < 39. */
    boolean rule3Priority(Valuation valuation) {
        return valuation.getPriority() < 39;
    }

    /** VALUAT_04: amount > 250. */
    boolean rule4Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_05: limitAmount > 5000. */
    boolean rule5LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_06: attempts > 8. */
    boolean rule6Attempts(Valuation valuation) {
        return valuation.getAttempts() > 8;
    }

    /** VALUAT_07: score < 2. */
    boolean rule7Score(Valuation valuation) {
        return valuation.getScore() < 2;
    }
}
