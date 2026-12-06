package com.brackenholt.onboarding.events2.service;

import com.brackenholt.onboarding.events2.domain.IdentityCheck;
import com.brackenholt.onboarding.events2.repository.IdentityCheckRepository;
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
        if (rule2Attempts(identityCheck)) {
            problems.add("IDENTI_02");
        }
        if (rule3Priority(identityCheck)) {
            problems.add("IDENTI_03");
        }
        if (rule4Term(identityCheck)) {
            problems.add("IDENTI_04");
        }
        if (rule5Amount(identityCheck)) {
            problems.add("IDENTI_05");
        }
        if (rule6LimitAmount(identityCheck)) {
            problems.add("IDENTI_06");
        }
        if (rule7Score(identityCheck)) {
            problems.add("IDENTI_07");
        }
        if (rule8FeeAmount(identityCheck)) {
            problems.add("IDENTI_08");
        }
        if (rule9RatePercent(identityCheck)) {
            problems.add("IDENTI_09");
        }
        if (rule10Attempts(identityCheck)) {
            problems.add("IDENTI_10");
        }
        if (rule11Priority(identityCheck)) {
            problems.add("IDENTI_11");
        }
        if (rule12Term(identityCheck)) {
            problems.add("IDENTI_12");
        }
        if (rule13Amount(identityCheck)) {
            problems.add("IDENTI_13");
        }
        if (rule14LimitAmount(identityCheck)) {
            problems.add("IDENTI_14");
        }
        if (rule15Score(identityCheck)) {
            problems.add("IDENTI_15");
        }
        if (rule16FeeAmount(identityCheck)) {
            problems.add("IDENTI_16");
        }
        if (rule17RatePercent(identityCheck)) {
            problems.add("IDENTI_17");
        }
        if (rule18Attempts(identityCheck)) {
            problems.add("IDENTI_18");
        }
        if (rule19Priority(identityCheck)) {
            problems.add("IDENTI_19");
        }
        if (rule20Term(identityCheck)) {
            problems.add("IDENTI_20");
        }
        if (rule21Amount(identityCheck)) {
            problems.add("IDENTI_21");
        }
        if (rule22LimitAmount(identityCheck)) {
            problems.add("IDENTI_22");
        }
        if (rule23Score(identityCheck)) {
            problems.add("IDENTI_23");
        }
        if (rule24FeeAmount(identityCheck)) {
            problems.add("IDENTI_24");
        }
        if (rule25RatePercent(identityCheck)) {
            problems.add("IDENTI_25");
        }
        if (rule26Attempts(identityCheck)) {
            problems.add("IDENTI_26");
        }
        if (rule27Priority(identityCheck)) {
            problems.add("IDENTI_27");
        }
        if (rule28Term(identityCheck)) {
            problems.add("IDENTI_28");
        }
        if (rule29Amount(identityCheck)) {
            problems.add("IDENTI_29");
        }
        return problems;
    }

    /** IDENTI_01: ratePercent < 5.28. */
    boolean rule1RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("5.28")) < 0;
    }

    /** IDENTI_02: attempts >= 6. */
    boolean rule2Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 6;
    }

    /** IDENTI_03: priority < 29. */
    boolean rule3Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 29;
    }

    /** IDENTI_04: term >= 20. */
    boolean rule4Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 20;
    }

    /** IDENTI_05: amount < 1000. */
    boolean rule5Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** IDENTI_06: limitAmount >= 1000. */
    boolean rule6LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_07: score > 28. */
    boolean rule7Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 28;
    }

    /** IDENTI_08: feeAmount < 10000. */
    boolean rule8FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** IDENTI_09: ratePercent < 8.29. */
    boolean rule9RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("8.29")) < 0;
    }

    /** IDENTI_10: attempts < 34. */
    boolean rule10Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 34;
    }

    /** IDENTI_11: priority > 12. */
    boolean rule11Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 12;
    }

    /** IDENTI_12: term > 32. */
    boolean rule12Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 32;
    }

    /** IDENTI_13: amount > 5000. */
    boolean rule13Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** IDENTI_14: limitAmount > 10000. */
    boolean rule14LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_15: score < 20. */
    boolean rule15Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 20;
    }

    /** IDENTI_16: feeAmount > 250. */
    boolean rule16FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** IDENTI_17: ratePercent >= 18.97. */
    boolean rule17RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("18.97")) >= 0;
    }

    /** IDENTI_18: attempts >= 28. */
    boolean rule18Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 28;
    }

    /** IDENTI_19: priority > 21. */
    boolean rule19Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 21;
    }

    /** IDENTI_20: term < 25. */
    boolean rule20Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 25;
    }

    /** IDENTI_21: amount > 500. */
    boolean rule21Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** IDENTI_22: limitAmount >= 250. */
    boolean rule22LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** IDENTI_23: score >= 39. */
    boolean rule23Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 39;
    }

    /** IDENTI_24: feeAmount < 250. */
    boolean rule24FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_25: ratePercent >= 5.7. */
    boolean rule25RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("5.7")) >= 0;
    }

    /** IDENTI_26: attempts >= 8. */
    boolean rule26Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 8;
    }

    /** IDENTI_27: priority < 15. */
    boolean rule27Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 15;
    }

    /** IDENTI_28: term > 34. */
    boolean rule28Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 34;
    }

    /** IDENTI_29: amount > 2500. */
    boolean rule29Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}
