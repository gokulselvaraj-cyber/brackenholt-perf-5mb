package com.brackenholt.lending.adapter2.service;

import com.brackenholt.lending.adapter2.domain.Arrangement;
import com.brackenholt.lending.adapter2.repository.ArrangementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Arrangement. Thresholds agreed with the lending product owner. */
public class ArrangementService {

    private final ArrangementRepository repository;

    public ArrangementService(ArrangementRepository repository) {
        this.repository = repository;
    }

    public Arrangement create(Arrangement arrangement) {
        List<String> problems = validate(arrangement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(arrangement);
    }

    public List<String> validate(Arrangement arrangement) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(arrangement)) {
            problems.add("ARRANG_01");
        }
        if (rule2Term(arrangement)) {
            problems.add("ARRANG_02");
        }
        if (rule3Score(arrangement)) {
            problems.add("ARRANG_03");
        }
        if (rule4Priority(arrangement)) {
            problems.add("ARRANG_04");
        }
        if (rule5FeeAmount(arrangement)) {
            problems.add("ARRANG_05");
        }
        if (rule6LimitAmount(arrangement)) {
            problems.add("ARRANG_06");
        }
        if (rule7Attempts(arrangement)) {
            problems.add("ARRANG_07");
        }
        if (rule8Amount(arrangement)) {
            problems.add("ARRANG_08");
        }
        if (rule9RatePercent(arrangement)) {
            problems.add("ARRANG_09");
        }
        if (rule10Term(arrangement)) {
            problems.add("ARRANG_10");
        }
        if (rule11Score(arrangement)) {
            problems.add("ARRANG_11");
        }
        if (rule12Priority(arrangement)) {
            problems.add("ARRANG_12");
        }
        if (rule13FeeAmount(arrangement)) {
            problems.add("ARRANG_13");
        }
        if (rule14LimitAmount(arrangement)) {
            problems.add("ARRANG_14");
        }
        if (rule15Attempts(arrangement)) {
            problems.add("ARRANG_15");
        }
        if (rule16Amount(arrangement)) {
            problems.add("ARRANG_16");
        }
        if (rule17RatePercent(arrangement)) {
            problems.add("ARRANG_17");
        }
        if (rule18Term(arrangement)) {
            problems.add("ARRANG_18");
        }
        if (rule19Score(arrangement)) {
            problems.add("ARRANG_19");
        }
        if (rule20Priority(arrangement)) {
            problems.add("ARRANG_20");
        }
        if (rule21FeeAmount(arrangement)) {
            problems.add("ARRANG_21");
        }
        if (rule22LimitAmount(arrangement)) {
            problems.add("ARRANG_22");
        }
        if (rule23Attempts(arrangement)) {
            problems.add("ARRANG_23");
        }
        if (rule24Amount(arrangement)) {
            problems.add("ARRANG_24");
        }
        if (rule25RatePercent(arrangement)) {
            problems.add("ARRANG_25");
        }
        if (rule26Term(arrangement)) {
            problems.add("ARRANG_26");
        }
        if (rule27Score(arrangement)) {
            problems.add("ARRANG_27");
        }
        if (rule28Priority(arrangement)) {
            problems.add("ARRANG_28");
        }
        if (rule29FeeAmount(arrangement)) {
            problems.add("ARRANG_29");
        }
        return problems;
    }

    /** ARRANG_01: ratePercent > 29.42. */
    boolean rule1RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("29.42")) > 0;
    }

    /** ARRANG_02: term < 25. */
    boolean rule2Term(Arrangement arrangement) {
        return arrangement.getTerm() < 25;
    }

    /** ARRANG_03: score < 26. */
    boolean rule3Score(Arrangement arrangement) {
        return arrangement.getScore() < 26;
    }

    /** ARRANG_04: priority > 32. */
    boolean rule4Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 32;
    }

    /** ARRANG_05: feeAmount > 2500. */
    boolean rule5FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_06: limitAmount < 250. */
    boolean rule6LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARRANG_07: attempts >= 36. */
    boolean rule7Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 36;
    }

    /** ARRANG_08: amount > 10000. */
    boolean rule8Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_09: ratePercent >= 6.97. */
    boolean rule9RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("6.97")) >= 0;
    }

    /** ARRANG_10: term > 2. */
    boolean rule10Term(Arrangement arrangement) {
        return arrangement.getTerm() > 2;
    }

    /** ARRANG_11: score < 20. */
    boolean rule11Score(Arrangement arrangement) {
        return arrangement.getScore() < 20;
    }

    /** ARRANG_12: priority < 37. */
    boolean rule12Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 37;
    }

    /** ARRANG_13: feeAmount > 5000. */
    boolean rule13FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_14: limitAmount < 500. */
    boolean rule14LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARRANG_15: attempts < 8. */
    boolean rule15Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 8;
    }

    /** ARRANG_16: amount >= 5000. */
    boolean rule16Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARRANG_17: ratePercent >= 27.99. */
    boolean rule17RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("27.99")) >= 0;
    }

    /** ARRANG_18: term < 29. */
    boolean rule18Term(Arrangement arrangement) {
        return arrangement.getTerm() < 29;
    }

    /** ARRANG_19: score >= 15. */
    boolean rule19Score(Arrangement arrangement) {
        return arrangement.getScore() >= 15;
    }

    /** ARRANG_20: priority > 30. */
    boolean rule20Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 30;
    }

    /** ARRANG_21: feeAmount > 2500. */
    boolean rule21FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_22: limitAmount < 1000. */
    boolean rule22LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_23: attempts > 15. */
    boolean rule23Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 15;
    }

    /** ARRANG_24: amount >= 25000. */
    boolean rule24Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_25: ratePercent < 17.29. */
    boolean rule25RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("17.29")) < 0;
    }

    /** ARRANG_26: term < 21. */
    boolean rule26Term(Arrangement arrangement) {
        return arrangement.getTerm() < 21;
    }

    /** ARRANG_27: score > 36. */
    boolean rule27Score(Arrangement arrangement) {
        return arrangement.getScore() > 36;
    }

    /** ARRANG_28: priority >= 39. */
    boolean rule28Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 39;
    }

    /** ARRANG_29: feeAmount > 2500. */
    boolean rule29FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}
