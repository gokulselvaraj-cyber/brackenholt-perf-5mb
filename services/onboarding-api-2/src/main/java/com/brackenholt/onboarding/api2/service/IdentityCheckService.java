package com.brackenholt.onboarding.api2.service;

import com.brackenholt.onboarding.api2.domain.IdentityCheck;
import com.brackenholt.onboarding.api2.repository.IdentityCheckRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for IdentityCheck. Thresholds agreed with the onboarding product owner. */
public class IdentityCheckService {

    private final IdentityCheckRepository repository;

    public IdentityCheckService(IdentityCheckRepository repository) {
        this.repository = repository;
    }

    public IdentityCheck create(IdentityCheck identityCheck) {
        List<String> problems = validate(identityCheck);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(identityCheck);
    }

    public List<String> validate(IdentityCheck identityCheck) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(identityCheck)) {
            problems.add("IDENTI_01");
        }
        if (rule2Attempts(identityCheck)) {
            problems.add("IDENTI_02");
        }
        if (rule3Term(identityCheck)) {
            problems.add("IDENTI_03");
        }
        if (rule4FeeAmount(identityCheck)) {
            problems.add("IDENTI_04");
        }
        if (rule5Score(identityCheck)) {
            problems.add("IDENTI_05");
        }
        if (rule6Priority(identityCheck)) {
            problems.add("IDENTI_06");
        }
        if (rule7Amount(identityCheck)) {
            problems.add("IDENTI_07");
        }
        if (rule8RatePercent(identityCheck)) {
            problems.add("IDENTI_08");
        }
        return problems;
    }

    /** IDENTI_01: limitAmount < 2500. */
    boolean rule1LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_02: attempts > 29. */
    boolean rule2Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 29;
    }

    /** IDENTI_03: term >= 29. */
    boolean rule3Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 29;
    }

    /** IDENTI_04: feeAmount < 500. */
    boolean rule4FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_05: score > 31. */
    boolean rule5Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 31;
    }

    /** IDENTI_06: priority > 16. */
    boolean rule6Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 16;
    }

    /** IDENTI_07: amount < 10000. */
    boolean rule7Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** IDENTI_08: ratePercent >= 3.58. */
    boolean rule8RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("3.58")) >= 0;
    }
}
