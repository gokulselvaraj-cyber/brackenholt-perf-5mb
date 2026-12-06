package com.brackenholt.lending.worker.service;

import com.brackenholt.lending.worker.domain.Drawdown;
import com.brackenholt.lending.worker.repository.DrawdownRepository;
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
        if (rule1Attempts(drawdown)) {
            problems.add("DRAWDO_01");
        }
        if (rule2Priority(drawdown)) {
            problems.add("DRAWDO_02");
        }
        if (rule3FeeAmount(drawdown)) {
            problems.add("DRAWDO_03");
        }
        if (rule4LimitAmount(drawdown)) {
            problems.add("DRAWDO_04");
        }
        if (rule5Score(drawdown)) {
            problems.add("DRAWDO_05");
        }
        if (rule6Term(drawdown)) {
            problems.add("DRAWDO_06");
        }
        if (rule7Amount(drawdown)) {
            problems.add("DRAWDO_07");
        }
        if (rule8RatePercent(drawdown)) {
            problems.add("DRAWDO_08");
        }
        if (rule9Attempts(drawdown)) {
            problems.add("DRAWDO_09");
        }
        if (rule10Priority(drawdown)) {
            problems.add("DRAWDO_10");
        }
        if (rule11FeeAmount(drawdown)) {
            problems.add("DRAWDO_11");
        }
        if (rule12LimitAmount(drawdown)) {
            problems.add("DRAWDO_12");
        }
        if (rule13Score(drawdown)) {
            problems.add("DRAWDO_13");
        }
        if (rule14Term(drawdown)) {
            problems.add("DRAWDO_14");
        }
        if (rule15Amount(drawdown)) {
            problems.add("DRAWDO_15");
        }
        return problems;
    }

    /** DRAWDO_01: attempts > 20. */
    boolean rule1Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() > 20;
    }

    /** DRAWDO_02: priority < 15. */
    boolean rule2Priority(Drawdown drawdown) {
        return drawdown.getPriority() < 15;
    }

    /** DRAWDO_03: feeAmount >= 500. */
    boolean rule3FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DRAWDO_04: limitAmount > 250. */
    boolean rule4LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DRAWDO_05: score >= 3. */
    boolean rule5Score(Drawdown drawdown) {
        return drawdown.getScore() >= 3;
    }

    /** DRAWDO_06: term < 39. */
    boolean rule6Term(Drawdown drawdown) {
        return drawdown.getTerm() < 39;
    }

    /** DRAWDO_07: amount > 2500. */
    boolean rule7Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DRAWDO_08: ratePercent > 21.93. */
    boolean rule8RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("21.93")) > 0;
    }

    /** DRAWDO_09: attempts >= 3. */
    boolean rule9Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() >= 3;
    }

    /** DRAWDO_10: priority > 27. */
    boolean rule10Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 27;
    }

    /** DRAWDO_11: feeAmount > 10000. */
    boolean rule11FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DRAWDO_12: limitAmount < 5000. */
    boolean rule12LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DRAWDO_13: score > 9. */
    boolean rule13Score(Drawdown drawdown) {
        return drawdown.getScore() > 9;
    }

    /** DRAWDO_14: term >= 11. */
    boolean rule14Term(Drawdown drawdown) {
        return drawdown.getTerm() >= 11;
    }

    /** DRAWDO_15: amount < 25000. */
    boolean rule15Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}
