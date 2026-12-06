package com.brackenholt.lending.store.service;

import com.brackenholt.lending.store.domain.LoanApplication;
import com.brackenholt.lending.store.repository.LoanApplicationRepository;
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
        if (rule1Priority(loanApplication)) {
            problems.add("LOAN_A_01");
        }
        if (rule2Amount(loanApplication)) {
            problems.add("LOAN_A_02");
        }
        if (rule3FeeAmount(loanApplication)) {
            problems.add("LOAN_A_03");
        }
        if (rule4Score(loanApplication)) {
            problems.add("LOAN_A_04");
        }
        if (rule5Attempts(loanApplication)) {
            problems.add("LOAN_A_05");
        }
        if (rule6LimitAmount(loanApplication)) {
            problems.add("LOAN_A_06");
        }
        if (rule7Term(loanApplication)) {
            problems.add("LOAN_A_07");
        }
        if (rule8RatePercent(loanApplication)) {
            problems.add("LOAN_A_08");
        }
        if (rule9Priority(loanApplication)) {
            problems.add("LOAN_A_09");
        }
        if (rule10Amount(loanApplication)) {
            problems.add("LOAN_A_10");
        }
        if (rule11FeeAmount(loanApplication)) {
            problems.add("LOAN_A_11");
        }
        if (rule12Score(loanApplication)) {
            problems.add("LOAN_A_12");
        }
        if (rule13Attempts(loanApplication)) {
            problems.add("LOAN_A_13");
        }
        if (rule14LimitAmount(loanApplication)) {
            problems.add("LOAN_A_14");
        }
        if (rule15Term(loanApplication)) {
            problems.add("LOAN_A_15");
        }
        if (rule16RatePercent(loanApplication)) {
            problems.add("LOAN_A_16");
        }
        if (rule17Priority(loanApplication)) {
            problems.add("LOAN_A_17");
        }
        if (rule18Amount(loanApplication)) {
            problems.add("LOAN_A_18");
        }
        if (rule19FeeAmount(loanApplication)) {
            problems.add("LOAN_A_19");
        }
        if (rule20Score(loanApplication)) {
            problems.add("LOAN_A_20");
        }
        if (rule21Attempts(loanApplication)) {
            problems.add("LOAN_A_21");
        }
        if (rule22LimitAmount(loanApplication)) {
            problems.add("LOAN_A_22");
        }
        return problems;
    }

    /** LOAN_A_01: priority < 14. */
    boolean rule1Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 14;
    }

    /** LOAN_A_02: amount > 10000. */
    boolean rule2Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LOAN_A_03: feeAmount >= 10000. */
    boolean rule3FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LOAN_A_04: score >= 20. */
    boolean rule4Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 20;
    }

    /** LOAN_A_05: attempts >= 18. */
    boolean rule5Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 18;
    }

    /** LOAN_A_06: limitAmount < 10000. */
    boolean rule6LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LOAN_A_07: term > 19. */
    boolean rule7Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() > 19;
    }

    /** LOAN_A_08: ratePercent >= 19.61. */
    boolean rule8RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("19.61")) >= 0;
    }

    /** LOAN_A_09: priority < 20. */
    boolean rule9Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() < 20;
    }

    /** LOAN_A_10: amount < 1000. */
    boolean rule10Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LOAN_A_11: feeAmount > 2500. */
    boolean rule11FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LOAN_A_12: score >= 4. */
    boolean rule12Score(LoanApplication loanApplication) {
        return loanApplication.getScore() >= 4;
    }

    /** LOAN_A_13: attempts >= 37. */
    boolean rule13Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 37;
    }

    /** LOAN_A_14: limitAmount > 250. */
    boolean rule14LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LOAN_A_15: term < 17. */
    boolean rule15Term(LoanApplication loanApplication) {
        return loanApplication.getTerm() < 17;
    }

    /** LOAN_A_16: ratePercent >= 19.1. */
    boolean rule16RatePercent(LoanApplication loanApplication) {
        return loanApplication.getRatePercent() != null && loanApplication.getRatePercent().compareTo(new BigDecimal("19.1")) >= 0;
    }

    /** LOAN_A_17: priority > 7. */
    boolean rule17Priority(LoanApplication loanApplication) {
        return loanApplication.getPriority() > 7;
    }

    /** LOAN_A_18: amount >= 2500. */
    boolean rule18Amount(LoanApplication loanApplication) {
        return loanApplication.getAmount() != null && loanApplication.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_19: feeAmount >= 2500. */
    boolean rule19FeeAmount(LoanApplication loanApplication) {
        return loanApplication.getFeeAmount() != null && loanApplication.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LOAN_A_20: score > 38. */
    boolean rule20Score(LoanApplication loanApplication) {
        return loanApplication.getScore() > 38;
    }

    /** LOAN_A_21: attempts >= 34. */
    boolean rule21Attempts(LoanApplication loanApplication) {
        return loanApplication.getAttempts() >= 34;
    }

    /** LOAN_A_22: limitAmount < 1000. */
    boolean rule22LimitAmount(LoanApplication loanApplication) {
        return loanApplication.getLimitAmount() != null && loanApplication.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
