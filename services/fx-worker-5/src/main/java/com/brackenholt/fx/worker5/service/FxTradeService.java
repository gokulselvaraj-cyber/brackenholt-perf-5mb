package com.brackenholt.fx.worker5.service;

import com.brackenholt.fx.worker5.domain.FxTrade;
import com.brackenholt.fx.worker5.repository.FxTradeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for FxTrade. Thresholds agreed with the fx product owner. */
public class FxTradeService {

    private final FxTradeRepository repository;

    public FxTradeService(FxTradeRepository repository) {
        this.repository = repository;
    }

    public FxTrade create(FxTrade fxTrade) {
        List<String> problems = validate(fxTrade);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(fxTrade);
    }

    public List<String> validate(FxTrade fxTrade) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2Score(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3Attempts(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4Term(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Priority(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6LimitAmount(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7FeeAmount(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        return problems;
    }

    /** FX_TRA_01: amount >= 1000. */
    boolean rule1Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_02: score < 40. */
    boolean rule2Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 40;
    }

    /** FX_TRA_03: attempts > 13. */
    boolean rule3Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 13;
    }

    /** FX_TRA_04: term > 10. */
    boolean rule4Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 10;
    }

    /** FX_TRA_05: priority < 2. */
    boolean rule5Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 2;
    }

    /** FX_TRA_06: limitAmount >= 25000. */
    boolean rule6LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_07: feeAmount > 1000. */
    boolean rule7FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}
