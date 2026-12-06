package com.brackenholt.mortgages.admin.service;

import com.brackenholt.mortgages.admin.domain.MortgageCase;
import com.brackenholt.mortgages.admin.repository.MortgageCaseRepository;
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
        if (rule1Term(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Amount(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3Priority(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4Score(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5FeeAmount(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6Attempts(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7LimitAmount(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        return problems;
    }

    /** MORTGA_01: term > 4. */
    boolean rule1Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 4;
    }

    /** MORTGA_02: amount >= 5000. */
    boolean rule2Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_03: priority < 25. */
    boolean rule3Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 25;
    }

    /** MORTGA_04: score >= 5. */
    boolean rule4Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 5;
    }

    /** MORTGA_05: feeAmount < 250. */
    boolean rule5FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_06: attempts < 39. */
    boolean rule6Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 39;
    }

    /** MORTGA_07: limitAmount >= 10000. */
    boolean rule7LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}
