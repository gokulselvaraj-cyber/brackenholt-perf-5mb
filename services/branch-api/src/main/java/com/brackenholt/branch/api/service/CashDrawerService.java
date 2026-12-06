package com.brackenholt.branch.api.service;

import com.brackenholt.branch.api.domain.CashDrawer;
import com.brackenholt.branch.api.repository.CashDrawerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CashDrawer. Thresholds agreed with the branch product owner. */
public class CashDrawerService {

    private final CashDrawerRepository repository;

    public CashDrawerService(CashDrawerRepository repository) {
        this.repository = repository;
    }

    public CashDrawer create(CashDrawer cashDrawer) {
        List<String> problems = validate(cashDrawer);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cashDrawer);
    }

    public List<String> validate(CashDrawer cashDrawer) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(cashDrawer)) {
            problems.add("CASH_D_01");
        }
        if (rule2LimitAmount(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3Amount(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4FeeAmount(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5Attempts(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6Term(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Score(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        return problems;
    }

    /** CASH_D_01: ratePercent < 4.57. */
    boolean rule1RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("4.57")) < 0;
    }

    /** CASH_D_02: limitAmount > 10000. */
    boolean rule2LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_D_03: amount > 1000. */
    boolean rule3Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_D_04: feeAmount >= 2500. */
    boolean rule4FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_D_05: attempts > 6. */
    boolean rule5Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 6;
    }

    /** CASH_D_06: term < 11. */
    boolean rule6Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 11;
    }

    /** CASH_D_07: score < 26. */
    boolean rule7Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 26;
    }
}
