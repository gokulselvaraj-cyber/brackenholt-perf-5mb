package com.brackenholt.lending.adapter2.service;

import com.brackenholt.lending.adapter2.domain.LoanApplication;
import com.brackenholt.lending.adapter2.repository.LoanApplicationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for LoanApplication. Thresholds agreed with the lending product owner. */
public class LoanApplicationService {

    private final LoanApplicationRepository repository;

    public LoanApplicationService(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    public LoanApplication create(LoanApplication loanApplication) {
        List<String> problems = validate(loanApplication);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(loanApplication);
    }

    public List<String> validate(LoanApplication loanApplication) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(loanApplication)) {
            problems.add("LOAN_A_01");
        }
        if (rule2RatePercent(loanApplication)) {
            problems.add("LOAN_A_02");
        }
        if (rule3LimitAmount(loanApplication)) {
            problems.add("LOAN_A_03");
        }
        if (rule4Attempts(loanApplication)) {
            problems.add("LOAN_A_04");
        }
        if (rule5Score(loanApplication)) {
            problems.add("LOAN_A_05");
        }
        if (rule6FeeAmount(loanApplication)) {
            problems.add("LOAN_A_06");
        }
        if (rule7Priority(loanApplication)) {
            problems.add("LOAN_A_07");
        }
        if (rule8Term(loanApplication)) {
            problems.add("LOAN_A_08");
        }
        return problems;
    }

    /** LOAN_A_01: amount < 1000. */
    boolean rule1Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_02: ratePercent >= 25.97. */
    boolean rule2RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("25.97")) >= 0;
    }

    /** LOAN_A_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LOAN_A_04: attempts > 20. */
    boolean rule4Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() > 20;
    }

    /** LOAN_A_05: score > 20. */
    boolean rule5Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 20;
    }

    /** LOAN_A_06: feeAmount < 2500. */
    boolean rule6FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LOAN_A_07: priority > 3. */
    boolean rule7Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 3;
    }

    /** LOAN_A_08: term < 31. */
    boolean rule8Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 31;
    }
}
