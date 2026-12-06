package com.brackenholt.disputes.gateway.service;

import com.brackenholt.disputes.gateway.domain.Resolution;
import com.brackenholt.disputes.gateway.repository.ResolutionRepository;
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
        if (rule1FeeAmount(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2Score(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3LimitAmount(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4RatePercent(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5Amount(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Priority(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7Term(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8Attempts(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9FeeAmount(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10Score(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11LimitAmount(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12RatePercent(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13Amount(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Priority(resolution)) {
            problems.add("RESOLU_14");
        }
        return problems;
    }

    /** RESOLU_01: feeAmount > 5000. */
    boolean rule1FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_02: score >= 20. */
    boolean rule2Score(Resolution resolution) {
        return resolution.getScore() >= 20;
    }

    /** RESOLU_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_04: ratePercent >= 3.69. */
    boolean rule4RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("3.69")) >= 0;
    }

    /** RESOLU_05: amount < 2500. */
    boolean rule5Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_06: priority < 14. */
    boolean rule6Priority(Resolution resolution) {
        return resolution.getPriority() < 14;
    }

    /** RESOLU_07: term > 31. */
    boolean rule7Term(Resolution resolution) {
        return resolution.getTerm() > 31;
    }

    /** RESOLU_08: attempts < 11. */
    boolean rule8Attempts(Resolution resolution) {
        return resolution.getAttempts() < 11;
    }

    /** RESOLU_09: feeAmount > 1000. */
    boolean rule9FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_10: score < 39. */
    boolean rule10Score(Resolution resolution) {
        return resolution.getScore() < 39;
    }

    /** RESOLU_11: limitAmount > 2500. */
    boolean rule11LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_12: ratePercent < 24.82. */
    boolean rule12RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("24.82")) < 0;
    }

    /** RESOLU_13: amount >= 250. */
    boolean rule13Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_14: priority >= 7. */
    boolean rule14Priority(Resolution resolution) {
        return resolution.getPriority() >= 7;
    }
}
