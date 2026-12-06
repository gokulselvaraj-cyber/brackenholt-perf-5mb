package com.brackenholt.treasury.store.service;

import com.brackenholt.treasury.store.domain.Placement;
import com.brackenholt.treasury.store.repository.PlacementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Placement. Thresholds agreed with the treasury product owner. */
public class PlacementService {

    private final PlacementRepository repository;

    public PlacementService(PlacementRepository repository) {
        this.repository = repository;
    }

    public Placement create(Placement placement) {
        List<String> problems = validate(placement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(placement);
    }

    public List<String> validate(Placement placement) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(placement)) {
            problems.add("PLACEM_01");
        }
        if (rule2Priority(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3RatePercent(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Attempts(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5FeeAmount(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6Amount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Score(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Term(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9LimitAmount(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Priority(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11RatePercent(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Attempts(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13FeeAmount(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14Amount(placement)) {
            problems.add("PLACEM_14");
        }
        return problems;
    }

    /** PLACEM_01: limitAmount > 5000. */
    boolean rule1LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_02: priority > 18. */
    boolean rule2Priority(Placement placement) {
        return placement.getPriority() > 18;
    }

    /** PLACEM_03: ratePercent < 20.22. */
    boolean rule3RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.22")) < 0;
    }

    /** PLACEM_04: attempts > 39. */
    boolean rule4Attempts(Placement placement) {
        return placement.getAttempts() > 39;
    }

    /** PLACEM_05: feeAmount > 25000. */
    boolean rule5FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_06: amount < 25000. */
    boolean rule6Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_07: score < 11. */
    boolean rule7Score(Placement placement) {
        return placement.getScore() < 11;
    }

    /** PLACEM_08: term >= 24. */
    boolean rule8Term(Placement placement) {
        return placement.getTerm() >= 24;
    }

    /** PLACEM_09: limitAmount > 1000. */
    boolean rule9LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_10: priority > 13. */
    boolean rule10Priority(Placement placement) {
        return placement.getPriority() > 13;
    }

    /** PLACEM_11: ratePercent < 19.59. */
    boolean rule11RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("19.59")) < 0;
    }

    /** PLACEM_12: attempts >= 40. */
    boolean rule12Attempts(Placement placement) {
        return placement.getAttempts() >= 40;
    }

    /** PLACEM_13: feeAmount > 5000. */
    boolean rule13FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_14: amount > 1000. */
    boolean rule14Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}
