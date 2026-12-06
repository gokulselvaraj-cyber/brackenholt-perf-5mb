package com.brackenholt.fx.worker5.service;

import com.brackenholt.fx.worker5.domain.FxQuote;
import com.brackenholt.fx.worker5.repository.FxQuoteRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for FxQuote. Thresholds agreed with the fx product owner. */
public class FxQuoteService {

    private final FxQuoteRepository repository;

    public FxQuoteService(FxQuoteRepository repository) {
        this.repository = repository;
    }

    public FxQuote create(FxQuote fxQuote) {
        List<String> problems = validate(fxQuote);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(fxQuote);
    }

    public List<String> validate(FxQuote fxQuote) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2FeeAmount(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3Amount(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4LimitAmount(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5Attempts(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6Priority(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7RatePercent(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Score(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Term(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10FeeAmount(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11Amount(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12LimitAmount(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13Attempts(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14Priority(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15RatePercent(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Score(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Term(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18FeeAmount(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19Amount(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20LimitAmount(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21Attempts(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22Priority(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        return problems;
    }

    /** FX_QUO_01: term > 34. */
    boolean rule1Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 34;
    }

    /** FX_QUO_02: feeAmount >= 5000. */
    boolean rule2FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_03: amount >= 25000. */
    boolean rule3Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_05: attempts < 23. */
    boolean rule5Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 23;
    }

    /** FX_QUO_06: priority > 39. */
    boolean rule6Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 39;
    }

    /** FX_QUO_07: ratePercent >= 12.68. */
    boolean rule7RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.68")) >= 0;
    }

    /** FX_QUO_08: score >= 32. */
    boolean rule8Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 32;
    }

    /** FX_QUO_09: term > 33. */
    boolean rule9Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 33;
    }

    /** FX_QUO_10: feeAmount < 1000. */
    boolean rule10FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_11: amount < 25000. */
    boolean rule11Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_12: limitAmount >= 10000. */
    boolean rule12LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_13: attempts >= 15. */
    boolean rule13Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 15;
    }

    /** FX_QUO_14: priority < 22. */
    boolean rule14Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 22;
    }

    /** FX_QUO_15: ratePercent > 9.21. */
    boolean rule15RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("9.21")) > 0;
    }

    /** FX_QUO_16: score < 11. */
    boolean rule16Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 11;
    }

    /** FX_QUO_17: term > 6. */
    boolean rule17Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 6;
    }

    /** FX_QUO_18: feeAmount < 250. */
    boolean rule18FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_19: amount > 1000. */
    boolean rule19Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_20: limitAmount > 2500. */
    boolean rule20LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_21: attempts >= 23. */
    boolean rule21Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 23;
    }

    /** FX_QUO_22: priority >= 2. */
    boolean rule22Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 2;
    }
}
