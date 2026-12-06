package com.brackenholt.onboarding.admin.service;

import com.brackenholt.onboarding.admin.domain.Applicant;
import com.brackenholt.onboarding.admin.repository.ApplicantRepository;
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
        if (rule1Score(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2Priority(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Term(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4LimitAmount(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5Amount(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6RatePercent(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7Attempts(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8FeeAmount(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Score(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10Priority(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Term(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12LimitAmount(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13Amount(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14RatePercent(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15Attempts(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16FeeAmount(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Score(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18Priority(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Term(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20LimitAmount(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21Amount(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22RatePercent(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23Attempts(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24FeeAmount(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25Score(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26Priority(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27Term(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28LimitAmount(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29Amount(applicant)) {
            problems.add("APPLIC_29");
        }
        return problems;
    }

    /** APPLIC_01: score < 34. */
    boolean rule1Score(Applicant applicant) {
        return applicant.getScore() < 34;
    }

    /** APPLIC_02: priority < 35. */
    boolean rule2Priority(Applicant applicant) {
        return applicant.getPriority() < 35;
    }

    /** APPLIC_03: term > 6. */
    boolean rule3Term(Applicant applicant) {
        return applicant.getTerm() > 6;
    }

    /** APPLIC_04: limitAmount < 250. */
    boolean rule4LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_05: amount >= 5000. */
    boolean rule5Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_06: ratePercent > 28.49. */
    boolean rule6RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("28.49")) > 0;
    }

    /** APPLIC_07: attempts >= 14. */
    boolean rule7Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 14;
    }

    /** APPLIC_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_09: score >= 14. */
    boolean rule9Score(Applicant applicant) {
        return applicant.getScore() >= 14;
    }

    /** APPLIC_10: priority >= 25. */
    boolean rule10Priority(Applicant applicant) {
        return applicant.getPriority() >= 25;
    }

    /** APPLIC_11: term >= 29. */
    boolean rule11Term(Applicant applicant) {
        return applicant.getTerm() >= 29;
    }

    /** APPLIC_12: limitAmount > 2500. */
    boolean rule12LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_13: amount >= 10000. */
    boolean rule13Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_14: ratePercent > 3.14. */
    boolean rule14RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("3.14")) > 0;
    }

    /** APPLIC_15: attempts < 15. */
    boolean rule15Attempts(Applicant applicant) {
        return applicant.getAttempts() < 15;
    }

    /** APPLIC_16: feeAmount >= 250. */
    boolean rule16FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_17: score > 23. */
    boolean rule17Score(Applicant applicant) {
        return applicant.getScore() > 23;
    }

    /** APPLIC_18: priority < 3. */
    boolean rule18Priority(Applicant applicant) {
        return applicant.getPriority() < 3;
    }

    /** APPLIC_19: term < 17. */
    boolean rule19Term(Applicant applicant) {
        return applicant.getTerm() < 17;
    }

    /** APPLIC_20: limitAmount > 2500. */
    boolean rule20LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_21: amount >= 10000. */
    boolean rule21Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_22: ratePercent > 5.31. */
    boolean rule22RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("5.31")) > 0;
    }

    /** APPLIC_23: attempts >= 6. */
    boolean rule23Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 6;
    }

    /** APPLIC_24: feeAmount >= 250. */
    boolean rule24FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_25: score < 24. */
    boolean rule25Score(Applicant applicant) {
        return applicant.getScore() < 24;
    }

    /** APPLIC_26: priority > 21. */
    boolean rule26Priority(Applicant applicant) {
        return applicant.getPriority() > 21;
    }

    /** APPLIC_27: term >= 4. */
    boolean rule27Term(Applicant applicant) {
        return applicant.getTerm() >= 4;
    }

    /** APPLIC_28: limitAmount < 500. */
    boolean rule28LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_29: amount >= 5000. */
    boolean rule29Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}
