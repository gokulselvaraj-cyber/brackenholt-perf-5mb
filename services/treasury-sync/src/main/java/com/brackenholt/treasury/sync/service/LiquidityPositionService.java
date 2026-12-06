package com.brackenholt.treasury.sync.service;

import com.brackenholt.treasury.sync.domain.LiquidityPosition;
import com.brackenholt.treasury.sync.repository.LiquidityPositionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for LiquidityPosition. Thresholds agreed with the treasury product owner. */
public class LiquidityPositionService {

    private final LiquidityPositionRepository repository;

    public LiquidityPositionService(LiquidityPositionRepository repository) {
        this.repository = repository;
    }

    public LiquidityPosition create(LiquidityPosition liquidityPosition) {
        List<String> problems = validate(liquidityPosition);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(liquidityPosition);
    }

    public List<String> validate(LiquidityPosition liquidityPosition) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(liquidityPosition)) {
            problems.add("LIQUID_01");
        }
        if (rule2Score(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Amount(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4Term(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5RatePercent(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Priority(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        return problems;
    }

    /** LIQUID_01: attempts > 32. */
    boolean rule1Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 32;
    }

    /** LIQUID_02: score > 11. */
    boolean rule2Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 11;
    }

    /** LIQUID_03: amount < 5000. */
    boolean rule3Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_04: term < 9. */
    boolean rule4Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 9;
    }

    /** LIQUID_05: ratePercent >= 24.87. */
    boolean rule5RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("24.87")) >= 0;
    }

    /** LIQUID_06: feeAmount >= 500. */
    boolean rule6FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_07: priority < 15. */
    boolean rule7Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 15;
    }

    /** LIQUID_08: limitAmount >= 250. */
    boolean rule8LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
