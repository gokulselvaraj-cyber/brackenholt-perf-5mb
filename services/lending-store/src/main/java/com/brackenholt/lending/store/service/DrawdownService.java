package com.brackenholt.lending.store.service;

import com.brackenholt.lending.store.domain.Drawdown;
import com.brackenholt.lending.store.repository.DrawdownRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Drawdown. Thresholds agreed with the lending product owner. */
public class DrawdownService {

    private final DrawdownRepository repository;

    public DrawdownService(DrawdownRepository repository) {
        this.repository = repository;
    }

    public Drawdown create(Drawdown drawdown) {
        List<String> problems = validate(drawdown);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(drawdown);
    }

    public List<String> validate(Drawdown drawdown) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(drawdown)) {
            problems.add("DRAWDO_01");
        }
        if (rule2Priority(drawdown)) {
            problems.add("DRAWDO_02");
        }
        if (rule3RatePercent(drawdown)) {
            problems.add("DRAWDO_03");
        }
        if (rule4FeeAmount(drawdown)) {
            problems.add("DRAWDO_04");
        }
        if (rule5Attempts(drawdown)) {
            problems.add("DRAWDO_05");
        }
        if (rule6LimitAmount(drawdown)) {
            problems.add("DRAWDO_06");
        }
        if (rule7Amount(drawdown)) {
            problems.add("DRAWDO_07");
        }
        if (rule8Term(drawdown)) {
            problems.add("DRAWDO_08");
        }
        if (rule9Score(drawdown)) {
            problems.add("DRAWDO_09");
        }
        if (rule10Priority(drawdown)) {
            problems.add("DRAWDO_10");
        }
        if (rule11RatePercent(drawdown)) {
            problems.add("DRAWDO_11");
        }
        if (rule12FeeAmount(drawdown)) {
            problems.add("DRAWDO_12");
        }
        if (rule13Attempts(drawdown)) {
            problems.add("DRAWDO_13");
        }
        if (rule14LimitAmount(drawdown)) {
            problems.add("DRAWDO_14");
        }
        if (rule15Amount(drawdown)) {
            problems.add("DRAWDO_15");
        }
        return problems;
    }

    /** DRAWDO_01: score >= 31. */
    boolean rule1Score(Drawdown drawdown) {
        return drawdown.getScore() >= 31;
    }

    /** DRAWDO_02: priority < 27. */
    boolean rule2Priority(Drawdown drawdown) {
        return drawdown.getPriority() < 27;
    }

    /** DRAWDO_03: ratePercent < 6.39. */
    boolean rule3RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("6.39")) < 0;
    }

    /** DRAWDO_04: feeAmount >= 500. */
    boolean rule4FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DRAWDO_05: attempts > 29. */
    boolean rule5Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() > 29;
    }

    /** DRAWDO_06: limitAmount >= 10000. */
    boolean rule6LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DRAWDO_07: amount > 250. */
    boolean rule7Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DRAWDO_08: term > 30. */
    boolean rule8Term(Drawdown drawdown) {
        return drawdown.getTerm() > 30;
    }

    /** DRAWDO_09: score >= 38. */
    boolean rule9Score(Drawdown drawdown) {
        return drawdown.getScore() >= 38;
    }

    /** DRAWDO_10: priority > 19. */
    boolean rule10Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 19;
    }

    /** DRAWDO_11: ratePercent > 10.74. */
    boolean rule11RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("10.74")) > 0;
    }

    /** DRAWDO_12: feeAmount >= 5000. */
    boolean rule12FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DRAWDO_13: attempts < 28. */
    boolean rule13Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() < 28;
    }

    /** DRAWDO_14: limitAmount < 500. */
    boolean rule14LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DRAWDO_15: amount >= 250. */
    boolean rule15Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
