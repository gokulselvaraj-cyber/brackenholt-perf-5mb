package com.brackenholt.fraud.ops.service;

import com.brackenholt.fraud.ops.domain.Alert;
import com.brackenholt.fraud.ops.repository.AlertRepository;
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
        if (rule2Term(alert)) {
            problems.add("ALERT_02");
        }
        if (rule3Amount(alert)) {
            problems.add("ALERT_03");
        }
        if (rule4LimitAmount(alert)) {
            problems.add("ALERT_04");
        }
        if (rule5Priority(alert)) {
            problems.add("ALERT_05");
        }
        if (rule6Attempts(alert)) {
            problems.add("ALERT_06");
        }
        if (rule7Score(alert)) {
            problems.add("ALERT_07");
        }
        return problems;
    }

    /** ALERT_01: feeAmount < 10000. */
    boolean rule1FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ALERT_02: term < 38. */
    boolean rule2Term(Alert alert) {
        return alert.getTerm() < 38;
    }

    /** ALERT_03: amount >= 2500. */
    boolean rule3Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ALERT_04: limitAmount >= 10000. */
    boolean rule4LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ALERT_05: priority < 35. */
    boolean rule5Priority(Alert alert) {
        return alert.getPriority() < 35;
    }

    /** ALERT_06: attempts > 4. */
    boolean rule6Attempts(Alert alert) {
        return alert.getAttempts() > 4;
    }

    /** ALERT_07: score < 32. */
    boolean rule7Score(Alert alert) {
        return alert.getScore() < 32;
    }
}
