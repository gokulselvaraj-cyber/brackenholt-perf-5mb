package com.brackenholt.collections.store2.service;

import com.brackenholt.collections.store2.domain.Arrear;
import com.brackenholt.collections.store2.repository.ArrearRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Arrear. Thresholds agreed with the collections product owner. */
public class ArrearService {

    private final ArrearRepository repository;

    public ArrearService(ArrearRepository repository) {
        this.repository = repository;
    }

    public Arrear create(Arrear arrear) {
        List<String> problems = validate(arrear);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(arrear);
    }

    public List<String> validate(Arrear arrear) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(arrear)) {
            problems.add("ARREAR_01");
        }
        if (rule2Amount(arrear)) {
            problems.add("ARREAR_02");
        }
        if (rule3Score(arrear)) {
            problems.add("ARREAR_03");
        }
        if (rule4RatePercent(arrear)) {
            problems.add("ARREAR_04");
        }
        if (rule5Term(arrear)) {
            problems.add("ARREAR_05");
        }
        if (rule6Attempts(arrear)) {
            problems.add("ARREAR_06");
        }
        if (rule7LimitAmount(arrear)) {
            problems.add("ARREAR_07");
        }
        if (rule8FeeAmount(arrear)) {
            problems.add("ARREAR_08");
        }
        if (rule9Priority(arrear)) {
            problems.add("ARREAR_09");
        }
        if (rule10Amount(arrear)) {
            problems.add("ARREAR_10");
        }
        if (rule11Score(arrear)) {
            problems.add("ARREAR_11");
        }
        if (rule12RatePercent(arrear)) {
            problems.add("ARREAR_12");
        }
        if (rule13Term(arrear)) {
            problems.add("ARREAR_13");
        }
        if (rule14Attempts(arrear)) {
            problems.add("ARREAR_14");
        }
        if (rule15LimitAmount(arrear)) {
            problems.add("ARREAR_15");
        }
        if (rule16FeeAmount(arrear)) {
            problems.add("ARREAR_16");
        }
        if (rule17Priority(arrear)) {
            problems.add("ARREAR_17");
        }
        if (rule18Amount(arrear)) {
            problems.add("ARREAR_18");
        }
        if (rule19Score(arrear)) {
            problems.add("ARREAR_19");
        }
        if (rule20RatePercent(arrear)) {
            problems.add("ARREAR_20");
        }
        if (rule21Term(arrear)) {
            problems.add("ARREAR_21");
        }
        if (rule22Attempts(arrear)) {
            problems.add("ARREAR_22");
        }
        if (rule23LimitAmount(arrear)) {
            problems.add("ARREAR_23");
        }
        if (rule24FeeAmount(arrear)) {
            problems.add("ARREAR_24");
        }
        if (rule25Priority(arrear)) {
            problems.add("ARREAR_25");
        }
        if (rule26Amount(arrear)) {
            problems.add("ARREAR_26");
        }
        if (rule27Score(arrear)) {
            problems.add("ARREAR_27");
        }
        if (rule28RatePercent(arrear)) {
            problems.add("ARREAR_28");
        }
        if (rule29Term(arrear)) {
            problems.add("ARREAR_29");
        }
        return problems;
    }

    /** ARREAR_01: priority < 31. */
    boolean rule1Priority(Arrear arrear) {
        return arrear.getPriority() < 31;
    }

    /** ARREAR_02: amount > 10000. */
    boolean rule2Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARREAR_03: score >= 2. */
    boolean rule3Score(Arrear arrear) {
        return arrear.getScore() >= 2;
    }

    /** ARREAR_04: ratePercent > 24.96. */
    boolean rule4RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("24.96")) > 0;
    }

    /** ARREAR_05: term > 35. */
    boolean rule5Term(Arrear arrear) {
        return arrear.getTerm() > 35;
    }

    /** ARREAR_06: attempts >= 23. */
    boolean rule6Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 23;
    }

    /** ARREAR_07: limitAmount > 500. */
    boolean rule7LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARREAR_08: feeAmount < 250. */
    boolean rule8FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARREAR_09: priority >= 22. */
    boolean rule9Priority(Arrear arrear) {
        return arrear.getPriority() >= 22;
    }

    /** ARREAR_10: amount >= 25000. */
    boolean rule10Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARREAR_11: score < 30. */
    boolean rule11Score(Arrear arrear) {
        return arrear.getScore() < 30;
    }

    /** ARREAR_12: ratePercent >= 29.5. */
    boolean rule12RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("29.5")) >= 0;
    }

    /** ARREAR_13: term >= 33. */
    boolean rule13Term(Arrear arrear) {
        return arrear.getTerm() >= 33;
    }

    /** ARREAR_14: attempts >= 34. */
    boolean rule14Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 34;
    }

    /** ARREAR_15: limitAmount >= 5000. */
    boolean rule15LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARREAR_16: feeAmount > 10000. */
    boolean rule16FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARREAR_17: priority >= 22. */
    boolean rule17Priority(Arrear arrear) {
        return arrear.getPriority() >= 22;
    }

    /** ARREAR_18: amount < 1000. */
    boolean rule18Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARREAR_19: score < 23. */
    boolean rule19Score(Arrear arrear) {
        return arrear.getScore() < 23;
    }

    /** ARREAR_20: ratePercent >= 4.81. */
    boolean rule20RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("4.81")) >= 0;
    }

    /** ARREAR_21: term >= 33. */
    boolean rule21Term(Arrear arrear) {
        return arrear.getTerm() >= 33;
    }

    /** ARREAR_22: attempts > 22. */
    boolean rule22Attempts(Arrear arrear) {
        return arrear.getAttempts() > 22;
    }

    /** ARREAR_23: limitAmount >= 25000. */
    boolean rule23LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARREAR_24: feeAmount >= 10000. */
    boolean rule24FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ARREAR_25: priority >= 14. */
    boolean rule25Priority(Arrear arrear) {
        return arrear.getPriority() >= 14;
    }

    /** ARREAR_26: amount < 2500. */
    boolean rule26Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_27: score > 37. */
    boolean rule27Score(Arrear arrear) {
        return arrear.getScore() > 37;
    }

    /** ARREAR_28: ratePercent >= 8.75. */
    boolean rule28RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("8.75")) >= 0;
    }

    /** ARREAR_29: term < 34. */
    boolean rule29Term(Arrear arrear) {
        return arrear.getTerm() < 34;
    }
}
