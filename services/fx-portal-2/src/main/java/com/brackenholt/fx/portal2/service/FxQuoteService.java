package com.brackenholt.fx.portal2.service;

import com.brackenholt.fx.portal2.domain.FxQuote;
import com.brackenholt.fx.portal2.repository.FxQuoteRepository;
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
        if (rule1Amount(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2Priority(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3FeeAmount(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Attempts(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5LimitAmount(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6Score(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7RatePercent(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Term(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Amount(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Priority(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11FeeAmount(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Attempts(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13LimitAmount(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14Score(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15RatePercent(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Term(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Amount(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Priority(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19FeeAmount(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Attempts(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21LimitAmount(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22Score(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23RatePercent(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        return problems;
    }

    /** FX_QUO_01: amount > 500. */
    boolean rule1Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_02: priority > 21. */
    boolean rule2Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 21;
    }

    /** FX_QUO_03: feeAmount < 500. */
    boolean rule3FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_04: attempts > 15. */
    boolean rule4Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 15;
    }

    /** FX_QUO_05: limitAmount < 25000. */
    boolean rule5LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_06: score < 31. */
    boolean rule6Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 31;
    }

    /** FX_QUO_07: ratePercent < 11.35. */
    boolean rule7RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("11.35")) < 0;
    }

    /** FX_QUO_08: term >= 25. */
    boolean rule8Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 25;
    }

    /** FX_QUO_09: amount >= 25000. */
    boolean rule9Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_10: priority < 18. */
    boolean rule10Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 18;
    }

    /** FX_QUO_11: feeAmount >= 5000. */
    boolean rule11FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_12: attempts < 17. */
    boolean rule12Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 17;
    }

    /** FX_QUO_13: limitAmount > 250. */
    boolean rule13LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_14: score < 2. */
    boolean rule14Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 2;
    }

    /** FX_QUO_15: ratePercent >= 28.18. */
    boolean rule15RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("28.18")) >= 0;
    }

    /** FX_QUO_16: term < 2. */
    boolean rule16Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 2;
    }

    /** FX_QUO_17: amount < 2500. */
    boolean rule17Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_18: priority > 15. */
    boolean rule18Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 15;
    }

    /** FX_QUO_19: feeAmount >= 500. */
    boolean rule19FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_20: attempts < 38. */
    boolean rule20Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 38;
    }

    /** FX_QUO_21: limitAmount < 2500. */
    boolean rule21LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_22: score < 26. */
    boolean rule22Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 26;
    }

    /** FX_QUO_23: ratePercent < 20.18. */
    boolean rule23RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("20.18")) < 0;
    }
}
