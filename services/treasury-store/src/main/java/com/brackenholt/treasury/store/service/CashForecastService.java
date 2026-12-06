package com.brackenholt.treasury.store.service;

import com.brackenholt.treasury.store.domain.CashForecast;
import com.brackenholt.treasury.store.repository.CashForecastRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CashForecast. Thresholds agreed with the treasury product owner. */
public class CashForecastService {

    private final CashForecastRepository repository;

    public CashForecastService(CashForecastRepository repository) {
        this.repository = repository;
    }

    public CashForecast create(CashForecast cashForecast) {
        List<String> problems = validate(cashForecast);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cashForecast);
    }

    public List<String> validate(CashForecast cashForecast) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2Amount(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3LimitAmount(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Priority(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5FeeAmount(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Score(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7RatePercent(cashForecast)) {
            problems.add("CASH_F_07");
        }
        return problems;
    }

    /** CASH_F_01: attempts >= 22. */
    boolean rule1Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 22;
    }

    /** CASH_F_02: amount >= 5000. */
    boolean rule2Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_04: priority >= 4. */
    boolean rule4Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 4;
    }

    /** CASH_F_05: feeAmount >= 250. */
    boolean rule5FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_06: score < 16. */
    boolean rule6Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 16;
    }

    /** CASH_F_07: ratePercent < 16.44. */
    boolean rule7RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("16.44")) < 0;
    }
}
