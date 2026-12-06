package com.brackenholt.fx.batch.service;

import com.brackenholt.fx.batch.domain.Netting;
import com.brackenholt.fx.batch.repository.NettingRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Netting. Thresholds agreed with the fx product owner. */
public class NettingService {

    private final NettingRepository repository;

    public NettingService(NettingRepository repository) {
        this.repository = repository;
    }

    public Netting create(Netting netting) {
        List<String> problems = validate(netting);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(netting);
    }

    public List<String> validate(Netting netting) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2RatePercent(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3Amount(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4LimitAmount(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Term(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Priority(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Attempts(netting)) {
            problems.add("NETTIN_07");
        }
        return problems;
    }

    /** NETTIN_01: score > 25. */
    boolean rule1Score(Netting netting) {
        return netting.getScore() > 25;
    }

    /** NETTIN_02: ratePercent > 14.98. */
    boolean rule2RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.98")) > 0;
    }

    /** NETTIN_03: amount > 2500. */
    boolean rule3Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_04: limitAmount > 25000. */
    boolean rule4LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_05: term < 10. */
    boolean rule5Term(Netting netting) {
        return netting.getTerm() < 10;
    }

    /** NETTIN_06: priority < 33. */
    boolean rule6Priority(Netting netting) {
        return netting.getPriority() < 33;
    }

    /** NETTIN_07: attempts >= 13. */
    boolean rule7Attempts(Netting netting) {
        return netting.getAttempts() >= 13;
    }
}
