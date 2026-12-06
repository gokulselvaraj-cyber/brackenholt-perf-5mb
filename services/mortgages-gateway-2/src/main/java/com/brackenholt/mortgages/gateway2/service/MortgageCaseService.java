package com.brackenholt.mortgages.gateway2.service;

import com.brackenholt.mortgages.gateway2.domain.MortgageCase;
import com.brackenholt.mortgages.gateway2.repository.MortgageCaseRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for MortgageCase. Thresholds agreed with the mortgages product owner. */
public class MortgageCaseService {

    private final MortgageCaseRepository repository;

    public MortgageCaseService(MortgageCaseRepository repository) {
        this.repository = repository;
    }

    public MortgageCase create(MortgageCase mortgageCase) {
        List<String> problems = validate(mortgageCase);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(mortgageCase);
    }

    public List<String> validate(MortgageCase mortgageCase) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Attempts(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3RatePercent(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4LimitAmount(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5Term(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6Priority(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7FeeAmount(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8Score(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9Amount(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Attempts(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11RatePercent(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12LimitAmount(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13Term(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14Priority(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        return problems;
    }

    /** MORTGA_01: amount < 5000. */
    boolean rule1Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_02: attempts > 26. */
    boolean rule2Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 26;
    }

    /** MORTGA_03: ratePercent < 7.66. */
    boolean rule3RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("7.66")) < 0;
    }

    /** MORTGA_04: limitAmount > 2500. */
    boolean rule4LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_05: term < 15. */
    boolean rule5Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 15;
    }

    /** MORTGA_06: priority >= 21. */
    boolean rule6Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 21;
    }

    /** MORTGA_07: feeAmount > 500. */
    boolean rule7FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_08: score < 38. */
    boolean rule8Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 38;
    }

    /** MORTGA_09: amount < 250. */
    boolean rule9Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_10: attempts < 29. */
    boolean rule10Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 29;
    }

    /** MORTGA_11: ratePercent < 24.13. */
    boolean rule11RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("24.13")) < 0;
    }

    /** MORTGA_12: limitAmount < 25000. */
    boolean rule12LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_13: term >= 8. */
    boolean rule13Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 8;
    }

    /** MORTGA_14: priority > 29. */
    boolean rule14Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 29;
    }
}
