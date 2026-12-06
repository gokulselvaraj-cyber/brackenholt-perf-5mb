package com.brackenholt.onboarding.events2.service;

import com.brackenholt.onboarding.events2.domain.Applicant;
import com.brackenholt.onboarding.events2.repository.ApplicantRepository;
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
        if (rule2LimitAmount(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3RatePercent(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4Term(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5Amount(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6Score(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7FeeAmount(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8Priority(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Attempts(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10LimitAmount(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11RatePercent(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12Term(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13Amount(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14Score(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15FeeAmount(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16Priority(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Attempts(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18LimitAmount(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19RatePercent(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20Term(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21Amount(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22Score(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23FeeAmount(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24Priority(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25Attempts(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26LimitAmount(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27RatePercent(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28Term(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29Amount(applicant)) {
            problems.add("APPLIC_29");
        }
        if (rule30Score(applicant)) {
            problems.add("APPLIC_30");
        }
        return problems;
    }

    /** APPLIC_01: attempts >= 14. */
    boolean rule1Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 14;
    }

    /** APPLIC_02: limitAmount > 25000. */
    boolean rule2LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_03: ratePercent < 29.75. */
    boolean rule3RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("29.75")) < 0;
    }

    /** APPLIC_04: term > 38. */
    boolean rule4Term(Applicant applicant) {
        return applicant.getTerm() > 38;
    }

    /** APPLIC_05: amount > 25000. */
    boolean rule5Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_06: score > 5. */
    boolean rule6Score(Applicant applicant) {
        return applicant.getScore() > 5;
    }

    /** APPLIC_07: feeAmount > 10000. */
    boolean rule7FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_08: priority > 40. */
    boolean rule8Priority(Applicant applicant) {
        return applicant.getPriority() > 40;
    }

    /** APPLIC_09: attempts < 7. */
    boolean rule9Attempts(Applicant applicant) {
        return applicant.getAttempts() < 7;
    }

    /** APPLIC_10: limitAmount > 500. */
    boolean rule10LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_11: ratePercent >= 11.07. */
    boolean rule11RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("11.07")) >= 0;
    }

    /** APPLIC_12: term < 5. */
    boolean rule12Term(Applicant applicant) {
        return applicant.getTerm() < 5;
    }

    /** APPLIC_13: amount > 500. */
    boolean rule13Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_14: score > 27. */
    boolean rule14Score(Applicant applicant) {
        return applicant.getScore() > 27;
    }

    /** APPLIC_15: feeAmount >= 250. */
    boolean rule15FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_16: priority >= 14. */
    boolean rule16Priority(Applicant applicant) {
        return applicant.getPriority() >= 14;
    }

    /** APPLIC_17: attempts < 28. */
    boolean rule17Attempts(Applicant applicant) {
        return applicant.getAttempts() < 28;
    }

    /** APPLIC_18: limitAmount > 5000. */
    boolean rule18LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_19: ratePercent >= 27.55. */
    boolean rule19RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("27.55")) >= 0;
    }

    /** APPLIC_20: term >= 30. */
    boolean rule20Term(Applicant applicant) {
        return applicant.getTerm() >= 30;
    }

    /** APPLIC_21: amount >= 500. */
    boolean rule21Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_22: score > 25. */
    boolean rule22Score(Applicant applicant) {
        return applicant.getScore() > 25;
    }

    /** APPLIC_23: feeAmount >= 10000. */
    boolean rule23FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_24: priority >= 40. */
    boolean rule24Priority(Applicant applicant) {
        return applicant.getPriority() >= 40;
    }

    /** APPLIC_25: attempts >= 18. */
    boolean rule25Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 18;
    }

    /** APPLIC_26: limitAmount > 1000. */
    boolean rule26LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_27: ratePercent >= 25.89. */
    boolean rule27RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("25.89")) >= 0;
    }

    /** APPLIC_28: term < 34. */
    boolean rule28Term(Applicant applicant) {
        return applicant.getTerm() < 34;
    }

    /** APPLIC_29: amount < 250. */
    boolean rule29Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_30: score < 9. */
    boolean rule30Score(Applicant applicant) {
        return applicant.getScore() < 9;
    }
}
