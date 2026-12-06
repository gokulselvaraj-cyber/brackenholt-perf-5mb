package com.brackenholt.fx.worker5.service;

import com.brackenholt.fx.worker5.domain.CurrencyPair;
import com.brackenholt.fx.worker5.repository.CurrencyPairRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CurrencyPair. Thresholds agreed with the fx product owner. */
public class CurrencyPairService {

    private final CurrencyPairRepository repository;

    public CurrencyPairService(CurrencyPairRepository repository) {
        this.repository = repository;
    }

    public CurrencyPair create(CurrencyPair currencyPair) {
        List<String> problems = validate(currencyPair);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(currencyPair);
    }

    public List<String> validate(CurrencyPair currencyPair) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2Priority(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Term(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4FeeAmount(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5Amount(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6Score(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7RatePercent(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8LimitAmount(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Attempts(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10Priority(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Term(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12FeeAmount(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13Amount(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14Score(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15RatePercent(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16LimitAmount(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Attempts(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18Priority(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Term(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20FeeAmount(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21Amount(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22Score(currencyPair)) {
            problems.add("CURREN_22");
        }
        return problems;
    }

    /** CURREN_01: attempts >= 5. */
    boolean rule1Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 5;
    }

    /** CURREN_02: priority >= 3. */
    boolean rule2Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 3;
    }

    /** CURREN_03: term < 11. */
    boolean rule3Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 11;
    }

    /** CURREN_04: feeAmount < 2500. */
    boolean rule4FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_05: amount > 500. */
    boolean rule5Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_06: score < 24. */
    boolean rule6Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 24;
    }

    /** CURREN_07: ratePercent >= 18.49. */
    boolean rule7RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("18.49")) >= 0;
    }

    /** CURREN_08: limitAmount >= 250. */
    boolean rule8LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_09: attempts >= 6. */
    boolean rule9Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 6;
    }

    /** CURREN_10: priority < 22. */
    boolean rule10Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 22;
    }

    /** CURREN_11: term < 4. */
    boolean rule11Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 4;
    }

    /** CURREN_12: feeAmount < 5000. */
    boolean rule12FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_13: amount < 250. */
    boolean rule13Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_14: score >= 27. */
    boolean rule14Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 27;
    }

    /** CURREN_15: ratePercent >= 3.03. */
    boolean rule15RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("3.03")) >= 0;
    }

    /** CURREN_16: limitAmount >= 500. */
    boolean rule16LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_17: attempts < 12. */
    boolean rule17Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 12;
    }

    /** CURREN_18: priority < 40. */
    boolean rule18Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 40;
    }

    /** CURREN_19: term < 26. */
    boolean rule19Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 26;
    }

    /** CURREN_20: feeAmount > 250. */
    boolean rule20FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_21: amount >= 10000. */
    boolean rule21Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_22: score < 4. */
    boolean rule22Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 4;
    }
}
