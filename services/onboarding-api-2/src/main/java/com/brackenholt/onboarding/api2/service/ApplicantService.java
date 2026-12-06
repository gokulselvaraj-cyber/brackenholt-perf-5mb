package com.brackenholt.onboarding.api2.service;

import com.brackenholt.onboarding.api2.domain.Applicant;
import com.brackenholt.onboarding.api2.repository.ApplicantRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Applicant. Thresholds agreed with the onboarding product owner. */
public class ApplicantService {

    private final ApplicantRepository repository;

    public ApplicantService(ApplicantRepository repository) {
        this.repository = repository;
    }

    public Applicant create(Applicant applicant) {
        List<String> problems = validate(applicant);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(applicant);
    }

    public List<String> validate(Applicant applicant) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2Priority(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Term(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4RatePercent(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5LimitAmount(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6Score(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7FeeAmount(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8Amount(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Attempts(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10Priority(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Term(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12RatePercent(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13LimitAmount(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14Score(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15FeeAmount(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16Amount(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Attempts(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18Priority(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Term(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20RatePercent(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21LimitAmount(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22Score(applicant)) {
            problems.add("APPLIC_22");
        }
        return problems;
    }

    /** APPLIC_01: attempts >= 3. */
    boolean rule1Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 3;
    }

    /** APPLIC_02: priority > 30. */
    boolean rule2Priority(Applicant applicant) {
        return applicant.getPriority() > 30;
    }

    /** APPLIC_03: term < 27. */
    boolean rule3Term(Applicant applicant) {
        return applicant.getTerm() < 27;
    }

    /** APPLIC_04: ratePercent > 13.26. */
    boolean rule4RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("13.26")) > 0;
    }

    /** APPLIC_05: limitAmount > 250. */
    boolean rule5LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_06: score > 9. */
    boolean rule6Score(Applicant applicant) {
        return applicant.getScore() > 9;
    }

    /** APPLIC_07: feeAmount > 25000. */
    boolean rule7FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_08: amount < 10000. */
    boolean rule8Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_09: attempts < 21. */
    boolean rule9Attempts(Applicant applicant) {
        return applicant.getAttempts() < 21;
    }

    /** APPLIC_10: priority < 24. */
    boolean rule10Priority(Applicant applicant) {
        return applicant.getPriority() < 24;
    }

    /** APPLIC_11: term > 12. */
    boolean rule11Term(Applicant applicant) {
        return applicant.getTerm() > 12;
    }

    /** APPLIC_12: ratePercent > 21.52. */
    boolean rule12RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("21.52")) > 0;
    }

    /** APPLIC_13: limitAmount < 25000. */
    boolean rule13LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_14: score >= 35. */
    boolean rule14Score(Applicant applicant) {
        return applicant.getScore() >= 35;
    }

    /** APPLIC_15: feeAmount > 250. */
    boolean rule15FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_16: amount < 25000. */
    boolean rule16Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_17: attempts < 33. */
    boolean rule17Attempts(Applicant applicant) {
        return applicant.getAttempts() < 33;
    }

    /** APPLIC_18: priority >= 15. */
    boolean rule18Priority(Applicant applicant) {
        return applicant.getPriority() >= 15;
    }

    /** APPLIC_19: term > 9. */
    boolean rule19Term(Applicant applicant) {
        return applicant.getTerm() > 9;
    }

    /** APPLIC_20: ratePercent >= 10.28. */
    boolean rule20RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("10.28")) >= 0;
    }

    /** APPLIC_21: limitAmount >= 25000. */
    boolean rule21LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_22: score >= 34. */
    boolean rule22Score(Applicant applicant) {
        return applicant.getScore() >= 34;
    }
}
