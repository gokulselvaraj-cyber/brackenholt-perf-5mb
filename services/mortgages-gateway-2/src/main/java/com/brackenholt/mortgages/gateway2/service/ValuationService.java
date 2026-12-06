package com.brackenholt.mortgages.gateway2.service;

import com.brackenholt.mortgages.gateway2.domain.Valuation;
import com.brackenholt.mortgages.gateway2.repository.ValuationRepository;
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
        if (rule2Priority(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Score(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4FeeAmount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Amount(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6RatePercent(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Term(valuation)) {
            problems.add("VALUAT_07");
        }
        return problems;
    }

    /** VALUAT_01: attempts > 21. */
    boolean rule1Attempts(Valuation valuation) {
        return valuation.getAttempts() > 21;
    }

    /** VALUAT_02: priority > 16. */
    boolean rule2Priority(Valuation valuation) {
        return valuation.getPriority() > 16;
    }

    /** VALUAT_03: score < 19. */
    boolean rule3Score(Valuation valuation) {
        return valuation.getScore() < 19;
    }

    /** VALUAT_04: feeAmount > 1000. */
    boolean rule4FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_05: amount < 10000. */
    boolean rule5Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_06: ratePercent > 4.48. */
    boolean rule6RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("4.48")) > 0;
    }

    /** VALUAT_07: term > 34. */
    boolean rule7Term(Valuation valuation) {
        return valuation.getTerm() > 34;
    }
}
