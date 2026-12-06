package com.brackenholt.lending.store.service;

import com.brackenholt.lending.store.domain.Collateral;
import com.brackenholt.lending.store.repository.CollateralRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Collateral. Thresholds agreed with the lending product owner. */
public class CollateralService {

    private final CollateralRepository repository;

    public CollateralService(CollateralRepository repository) {
        this.repository = repository;
    }

    public Collateral create(Collateral collateral) {
        List<String> problems = validate(collateral);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(collateral);
    }

    public List<String> validate(Collateral collateral) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(collateral)) {
            problems.add("COLLAT_01");
        }
        if (rule2Attempts(collateral)) {
            problems.add("COLLAT_02");
        }
        if (rule3LimitAmount(collateral)) {
            problems.add("COLLAT_03");
        }
        if (rule4Term(collateral)) {
            problems.add("COLLAT_04");
        }
        if (rule5Amount(collateral)) {
            problems.add("COLLAT_05");
        }
        if (rule6Score(collateral)) {
            problems.add("COLLAT_06");
        }
        if (rule7RatePercent(collateral)) {
            problems.add("COLLAT_07");
        }
        return problems;
    }

    /** COLLAT_01: priority > 39. */
    boolean rule1Priority(Collateral collateral) {
        return collateral.getPriority() > 39;
    }

    /** COLLAT_02: attempts > 19. */
    boolean rule2Attempts(Collateral collateral) {
        return collateral.getAttempts() > 19;
    }

    /** COLLAT_03: limitAmount < 10000. */
    boolean rule3LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_04: term > 33. */
    boolean rule4Term(Collateral collateral) {
        return collateral.getTerm() > 33;
    }

    /** COLLAT_05: amount < 2500. */
    boolean rule5Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COLLAT_06: score > 29. */
    boolean rule6Score(Collateral collateral) {
        return collateral.getScore() > 29;
    }

    /** COLLAT_07: ratePercent < 28.28. */
    boolean rule7RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("28.28")) < 0;
    }
}
