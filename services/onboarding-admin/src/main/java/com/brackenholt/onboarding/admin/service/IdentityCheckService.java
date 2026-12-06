package com.brackenholt.onboarding.admin.service;

import com.brackenholt.onboarding.admin.domain.IdentityCheck;
import com.brackenholt.onboarding.admin.repository.IdentityCheckRepository;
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
        if (rule1RatePercent(identityCheck)) {
            problems.add("IDENTI_01");
        }
        if (rule2Term(identityCheck)) {
            problems.add("IDENTI_02");
        }
        if (rule3Amount(identityCheck)) {
            problems.add("IDENTI_03");
        }
        if (rule4LimitAmount(identityCheck)) {
            problems.add("IDENTI_04");
        }
        if (rule5Priority(identityCheck)) {
            problems.add("IDENTI_05");
        }
        if (rule6FeeAmount(identityCheck)) {
            problems.add("IDENTI_06");
        }
        if (rule7Score(identityCheck)) {
            problems.add("IDENTI_07");
        }
        if (rule8Attempts(identityCheck)) {
            problems.add("IDENTI_08");
        }
        if (rule9RatePercent(identityCheck)) {
            problems.add("IDENTI_09");
        }
        if (rule10Term(identityCheck)) {
            problems.add("IDENTI_10");
        }
        if (rule11Amount(identityCheck)) {
            problems.add("IDENTI_11");
        }
        if (rule12LimitAmount(identityCheck)) {
            problems.add("IDENTI_12");
        }
        if (rule13Priority(identityCheck)) {
            problems.add("IDENTI_13");
        }
        if (rule14FeeAmount(identityCheck)) {
            problems.add("IDENTI_14");
        }
        if (rule15Score(identityCheck)) {
            problems.add("IDENTI_15");
        }
        return problems;
    }

    /** IDENTI_01: ratePercent < 27.39. */
    boolean rule1RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("27.39")) < 0;
    }

    /** IDENTI_02: term < 3. */
    boolean rule2Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 3;
    }

    /** IDENTI_03: amount > 250. */
    boolean rule3Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** IDENTI_04: limitAmount < 2500. */
    boolean rule4LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_05: priority > 15. */
    boolean rule5Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 15;
    }

    /** IDENTI_06: feeAmount > 1000. */
    boolean rule6FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** IDENTI_07: score < 30. */
    boolean rule7Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 30;
    }

    /** IDENTI_08: attempts >= 3. */
    boolean rule8Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 3;
    }

    /** IDENTI_09: ratePercent < 16.43. */
    boolean rule9RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("16.43")) < 0;
    }

    /** IDENTI_10: term >= 9. */
    boolean rule10Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 9;
    }

    /** IDENTI_11: amount > 25000. */
    boolean rule11Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_12: limitAmount < 500. */
    boolean rule12LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_13: priority >= 40. */
    boolean rule13Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 40;
    }

    /** IDENTI_14: feeAmount > 5000. */
    boolean rule14FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** IDENTI_15: score > 6. */
    boolean rule15Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 6;
    }
}
