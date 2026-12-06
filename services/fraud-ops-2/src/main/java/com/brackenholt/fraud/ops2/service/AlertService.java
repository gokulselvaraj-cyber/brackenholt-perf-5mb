package com.brackenholt.fraud.ops2.service;

import com.brackenholt.fraud.ops2.domain.Alert;
import com.brackenholt.fraud.ops2.repository.AlertRepository;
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
        if (rule1FeeAmount(alert)) {
            problems.add("ALERT_01");
        }
        if (rule2Amount(alert)) {
            problems.add("ALERT_02");
        }
        if (rule3RatePercent(alert)) {
            problems.add("ALERT_03");
        }
        if (rule4Term(alert)) {
            problems.add("ALERT_04");
        }
        if (rule5Priority(alert)) {
            problems.add("ALERT_05");
        }
        if (rule6LimitAmount(alert)) {
            problems.add("ALERT_06");
        }
        if (rule7Score(alert)) {
            problems.add("ALERT_07");
        }
        return problems;
    }

    /** ALERT_01: feeAmount < 500. */
    boolean rule1FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_02: amount >= 500. */
    boolean rule2Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ALERT_03: ratePercent > 5.09. */
    boolean rule3RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("5.09")) > 0;
    }

    /** ALERT_04: term >= 21. */
    boolean rule4Term(Alert alert) {
        return alert.getTerm() >= 21;
    }

    /** ALERT_05: priority > 36. */
    boolean rule5Priority(Alert alert) {
        return alert.getPriority() > 36;
    }

    /** ALERT_06: limitAmount < 500. */
    boolean rule6LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_07: score >= 3. */
    boolean rule7Score(Alert alert) {
        return alert.getScore() >= 3;
    }
}
