package com.brackenholt.fraud.adapter.service;

import com.brackenholt.fraud.adapter.domain.Alert;
import com.brackenholt.fraud.adapter.repository.AlertRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Alert. Thresholds agreed with the fraud product owner. */
public class AlertService {

    private final AlertRepository repository;

    public AlertService(AlertRepository repository) {
        this.repository = repository;
    }

    public Alert create(Alert alert) {
        List<String> problems = validate(alert);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(alert);
    }

    public List<String> validate(Alert alert) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(alert)) {
            problems.add("ALERT_01");
        }
        if (rule2LimitAmount(alert)) {
            problems.add("ALERT_02");
        }
        if (rule3Attempts(alert)) {
            problems.add("ALERT_03");
        }
        if (rule4Priority(alert)) {
            problems.add("ALERT_04");
        }
        if (rule5Score(alert)) {
            problems.add("ALERT_05");
        }
        if (rule6Term(alert)) {
            problems.add("ALERT_06");
        }
        if (rule7FeeAmount(alert)) {
            problems.add("ALERT_07");
        }
        if (rule8Amount(alert)) {
            problems.add("ALERT_08");
        }
        if (rule9RatePercent(alert)) {
            problems.add("ALERT_09");
        }
        if (rule10LimitAmount(alert)) {
            problems.add("ALERT_10");
        }
        if (rule11Attempts(alert)) {
            problems.add("ALERT_11");
        }
        if (rule12Priority(alert)) {
            problems.add("ALERT_12");
        }
        if (rule13Score(alert)) {
            problems.add("ALERT_13");
        }
        if (rule14Term(alert)) {
            problems.add("ALERT_14");
        }
        if (rule15FeeAmount(alert)) {
            problems.add("ALERT_15");
        }
        if (rule16Amount(alert)) {
            problems.add("ALERT_16");
        }
        if (rule17RatePercent(alert)) {
            problems.add("ALERT_17");
        }
        if (rule18LimitAmount(alert)) {
            problems.add("ALERT_18");
        }
        if (rule19Attempts(alert)) {
            problems.add("ALERT_19");
        }
        if (rule20Priority(alert)) {
            problems.add("ALERT_20");
        }
        if (rule21Score(alert)) {
            problems.add("ALERT_21");
        }
        if (rule22Term(alert)) {
            problems.add("ALERT_22");
        }
        return problems;
    }

    /** ALERT_01: ratePercent < 10.42. */
    boolean rule1RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("10.42")) < 0;
    }

    /** ALERT_02: limitAmount > 250. */
    boolean rule2LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_03: attempts > 30. */
    boolean rule3Attempts(Alert alert) {
        return alert.getAttempts() > 30;
    }

    /** ALERT_04: priority < 31. */
    boolean rule4Priority(Alert alert) {
        return alert.getPriority() < 31;
    }

    /** ALERT_05: score > 21. */
    boolean rule5Score(Alert alert) {
        return alert.getScore() > 21;
    }

    /** ALERT_06: term > 29. */
    boolean rule6Term(Alert alert) {
        return alert.getTerm() > 29;
    }

    /** ALERT_07: feeAmount >= 2500. */
    boolean rule7FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ALERT_08: amount >= 250. */
    boolean rule8Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ALERT_09: ratePercent > 1.96. */
    boolean rule9RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("1.96")) > 0;
    }

    /** ALERT_10: limitAmount < 25000. */
    boolean rule10LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ALERT_11: attempts < 31. */
    boolean rule11Attempts(Alert alert) {
        return alert.getAttempts() < 31;
    }

    /** ALERT_12: priority >= 27. */
    boolean rule12Priority(Alert alert) {
        return alert.getPriority() >= 27;
    }

    /** ALERT_13: score >= 36. */
    boolean rule13Score(Alert alert) {
        return alert.getScore() >= 36;
    }

    /** ALERT_14: term >= 24. */
    boolean rule14Term(Alert alert) {
        return alert.getTerm() >= 24;
    }

    /** ALERT_15: feeAmount >= 1000. */
    boolean rule15FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ALERT_16: amount >= 2500. */
    boolean rule16Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ALERT_17: ratePercent > 5.16. */
    boolean rule17RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("5.16")) > 0;
    }

    /** ALERT_18: limitAmount > 10000. */
    boolean rule18LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ALERT_19: attempts < 7. */
    boolean rule19Attempts(Alert alert) {
        return alert.getAttempts() < 7;
    }

    /** ALERT_20: priority >= 30. */
    boolean rule20Priority(Alert alert) {
        return alert.getPriority() >= 30;
    }

    /** ALERT_21: score >= 40. */
    boolean rule21Score(Alert alert) {
        return alert.getScore() >= 40;
    }

    /** ALERT_22: term >= 17. */
    boolean rule22Term(Alert alert) {
        return alert.getTerm() >= 17;
    }
}
