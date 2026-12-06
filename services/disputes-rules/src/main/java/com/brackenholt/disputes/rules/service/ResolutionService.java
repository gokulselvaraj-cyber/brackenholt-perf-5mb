package com.brackenholt.disputes.rules.service;

import com.brackenholt.disputes.rules.domain.Resolution;
import com.brackenholt.disputes.rules.repository.ResolutionRepository;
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
        if (rule1Amount(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2FeeAmount(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3Attempts(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4RatePercent(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5LimitAmount(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Priority(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7Term(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8Score(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9Amount(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10FeeAmount(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11Attempts(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12RatePercent(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13LimitAmount(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Priority(resolution)) {
            problems.add("RESOLU_14");
        }
        if (rule15Term(resolution)) {
            problems.add("RESOLU_15");
        }
        if (rule16Score(resolution)) {
            problems.add("RESOLU_16");
        }
        if (rule17Amount(resolution)) {
            problems.add("RESOLU_17");
        }
        if (rule18FeeAmount(resolution)) {
            problems.add("RESOLU_18");
        }
        if (rule19Attempts(resolution)) {
            problems.add("RESOLU_19");
        }
        if (rule20RatePercent(resolution)) {
            problems.add("RESOLU_20");
        }
        if (rule21LimitAmount(resolution)) {
            problems.add("RESOLU_21");
        }
        if (rule22Priority(resolution)) {
            problems.add("RESOLU_22");
        }
        if (rule23Term(resolution)) {
            problems.add("RESOLU_23");
        }
        if (rule24Score(resolution)) {
            problems.add("RESOLU_24");
        }
        if (rule25Amount(resolution)) {
            problems.add("RESOLU_25");
        }
        if (rule26FeeAmount(resolution)) {
            problems.add("RESOLU_26");
        }
        if (rule27Attempts(resolution)) {
            problems.add("RESOLU_27");
        }
        if (rule28RatePercent(resolution)) {
            problems.add("RESOLU_28");
        }
        if (rule29LimitAmount(resolution)) {
            problems.add("RESOLU_29");
        }
        if (rule30Priority(resolution)) {
            problems.add("RESOLU_30");
        }
        return problems;
    }

    /** RESOLU_01: amount < 10000. */
    boolean rule1Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_02: feeAmount < 500. */
    boolean rule2FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_03: attempts >= 23. */
    boolean rule3Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 23;
    }

    /** RESOLU_04: ratePercent > 6.91. */
    boolean rule4RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("6.91")) > 0;
    }

    /** RESOLU_05: limitAmount >= 2500. */
    boolean rule5LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RESOLU_06: priority < 7. */
    boolean rule6Priority(Resolution resolution) {
        return resolution.getPriority() < 7;
    }

    /** RESOLU_07: term < 9. */
    boolean rule7Term(Resolution resolution) {
        return resolution.getTerm() < 9;
    }

    /** RESOLU_08: score < 10. */
    boolean rule8Score(Resolution resolution) {
        return resolution.getScore() < 10;
    }

    /** RESOLU_09: amount > 250. */
    boolean rule9Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_10: feeAmount >= 10000. */
    boolean rule10FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_11: attempts > 7. */
    boolean rule11Attempts(Resolution resolution) {
        return resolution.getAttempts() > 7;
    }

    /** RESOLU_12: ratePercent >= 15.73. */
    boolean rule12RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("15.73")) >= 0;
    }

    /** RESOLU_13: limitAmount < 250. */
    boolean rule13LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_14: priority > 13. */
    boolean rule14Priority(Resolution resolution) {
        return resolution.getPriority() > 13;
    }

    /** RESOLU_15: term > 3. */
    boolean rule15Term(Resolution resolution) {
        return resolution.getTerm() > 3;
    }

    /** RESOLU_16: score > 27. */
    boolean rule16Score(Resolution resolution) {
        return resolution.getScore() > 27;
    }

    /** RESOLU_17: amount >= 2500. */
    boolean rule17Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RESOLU_18: feeAmount > 25000. */
    boolean rule18FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RESOLU_19: attempts >= 26. */
    boolean rule19Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 26;
    }

    /** RESOLU_20: ratePercent >= 25.16. */
    boolean rule20RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("25.16")) >= 0;
    }

    /** RESOLU_21: limitAmount >= 1000. */
    boolean rule21LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_22: priority > 34. */
    boolean rule22Priority(Resolution resolution) {
        return resolution.getPriority() > 34;
    }

    /** RESOLU_23: term > 9. */
    boolean rule23Term(Resolution resolution) {
        return resolution.getTerm() > 9;
    }

    /** RESOLU_24: score < 23. */
    boolean rule24Score(Resolution resolution) {
        return resolution.getScore() < 23;
    }

    /** RESOLU_25: amount < 250. */
    boolean rule25Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_26: feeAmount >= 250. */
    boolean rule26FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_27: attempts < 12. */
    boolean rule27Attempts(Resolution resolution) {
        return resolution.getAttempts() < 12;
    }

    /** RESOLU_28: ratePercent > 19.98. */
    boolean rule28RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("19.98")) > 0;
    }

    /** RESOLU_29: limitAmount >= 250. */
    boolean rule29LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_30: priority >= 7. */
    boolean rule30Priority(Resolution resolution) {
        return resolution.getPriority() >= 7;
    }
}
