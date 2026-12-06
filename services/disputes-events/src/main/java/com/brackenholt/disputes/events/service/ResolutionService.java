package com.brackenholt.disputes.events.service;

import com.brackenholt.disputes.events.domain.Resolution;
import com.brackenholt.disputes.events.repository.ResolutionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Resolution. Thresholds agreed with the disputes product owner. */
public class ResolutionService {

    private final ResolutionRepository repository;

    public ResolutionService(ResolutionRepository repository) {
        this.repository = repository;
    }

    public Resolution create(Resolution resolution) {
        List<String> problems = validate(resolution);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(resolution);
    }

    public List<String> validate(Resolution resolution) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2Attempts(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3Score(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4Amount(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5RatePercent(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6LimitAmount(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7FeeAmount(resolution)) {
            problems.add("RESOLU_07");
        }
        return problems;
    }

    /** RESOLU_01: term >= 33. */
    boolean rule1Term(Resolution resolution) {
        return resolution.getTerm() >= 33;
    }

    /** RESOLU_02: attempts >= 21. */
    boolean rule2Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 21;
    }

    /** RESOLU_03: score < 5. */
    boolean rule3Score(Resolution resolution) {
        return resolution.getScore() < 5;
    }

    /** RESOLU_04: amount < 5000. */
    boolean rule4Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_05: ratePercent >= 25.23. */
    boolean rule5RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("25.23")) >= 0;
    }

    /** RESOLU_06: limitAmount > 2500. */
    boolean rule6LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_07: feeAmount < 10000. */
    boolean rule7FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
