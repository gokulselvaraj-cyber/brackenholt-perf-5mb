package com.brackenholt.fx.batch.service;

import com.brackenholt.fx.batch.domain.CurrencyPair;
import com.brackenholt.fx.batch.repository.CurrencyPairRepository;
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
        if (rule1Amount(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2FeeAmount(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Score(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Attempts(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5RatePercent(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6Priority(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7LimitAmount(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8Term(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Amount(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10FeeAmount(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Score(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Attempts(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13RatePercent(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14Priority(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15LimitAmount(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16Term(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Amount(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18FeeAmount(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Score(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Attempts(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21RatePercent(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22Priority(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23LimitAmount(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24Term(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Amount(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26FeeAmount(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Score(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Attempts(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29RatePercent(currencyPair)) {
            problems.add("CURREN_29");
        }
        return problems;
    }

    /** CURREN_01: amount < 250. */
    boolean rule1Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_02: feeAmount < 2500. */
    boolean rule2FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_03: score >= 20. */
    boolean rule3Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 20;
    }

    /** CURREN_04: attempts < 13. */
    boolean rule4Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 13;
    }

    /** CURREN_05: ratePercent > 17.45. */
    boolean rule5RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("17.45")) > 0;
    }

    /** CURREN_06: priority > 6. */
    boolean rule6Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 6;
    }

    /** CURREN_07: limitAmount > 2500. */
    boolean rule7LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_08: term >= 4. */
    boolean rule8Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 4;
    }

    /** CURREN_09: amount < 500. */
    boolean rule9Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_10: feeAmount < 2500. */
    boolean rule10FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_11: score >= 25. */
    boolean rule11Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 25;
    }

    /** CURREN_12: attempts >= 12. */
    boolean rule12Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 12;
    }

    /** CURREN_13: ratePercent > 2.46. */
    boolean rule13RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("2.46")) > 0;
    }

    /** CURREN_14: priority < 30. */
    boolean rule14Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 30;
    }

    /** CURREN_15: limitAmount >= 250. */
    boolean rule15LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_16: term > 31. */
    boolean rule16Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 31;
    }

    /** CURREN_17: amount < 500. */
    boolean rule17Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_18: feeAmount > 10000. */
    boolean rule18FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_19: score > 5. */
    boolean rule19Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 5;
    }

    /** CURREN_20: attempts < 20. */
    boolean rule20Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 20;
    }

    /** CURREN_21: ratePercent >= 23.06. */
    boolean rule21RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("23.06")) >= 0;
    }

    /** CURREN_22: priority < 39. */
    boolean rule22Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 39;
    }

    /** CURREN_23: limitAmount > 1000. */
    boolean rule23LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_24: term > 11. */
    boolean rule24Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 11;
    }

    /** CURREN_25: amount >= 10000. */
    boolean rule25Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_26: feeAmount >= 5000. */
    boolean rule26FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_27: score > 27. */
    boolean rule27Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 27;
    }

    /** CURREN_28: attempts > 34. */
    boolean rule28Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 34;
    }

    /** CURREN_29: ratePercent > 2.56. */
    boolean rule29RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("2.56")) > 0;
    }
}
