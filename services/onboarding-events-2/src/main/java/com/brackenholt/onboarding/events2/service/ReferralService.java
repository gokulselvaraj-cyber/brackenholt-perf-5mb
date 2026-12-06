package com.brackenholt.onboarding.events2.service;

import com.brackenholt.onboarding.events2.domain.Referral;
import com.brackenholt.onboarding.events2.repository.ReferralRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Referral. Thresholds agreed with the onboarding product owner. */
public class ReferralService {

    private final ReferralRepository repository;

    public ReferralService(ReferralRepository repository) {
        this.repository = repository;
    }

    public Referral create(Referral referral) {
        List<String> problems = validate(referral);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(referral);
    }

    public List<String> validate(Referral referral) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(referral)) {
            problems.add("REFERR_01");
        }
        if (rule2LimitAmount(referral)) {
            problems.add("REFERR_02");
        }
        if (rule3FeeAmount(referral)) {
            problems.add("REFERR_03");
        }
        if (rule4Attempts(referral)) {
            problems.add("REFERR_04");
        }
        if (rule5Term(referral)) {
            problems.add("REFERR_05");
        }
        if (rule6Priority(referral)) {
            problems.add("REFERR_06");
        }
        if (rule7RatePercent(referral)) {
            problems.add("REFERR_07");
        }
        if (rule8Amount(referral)) {
            problems.add("REFERR_08");
        }
        if (rule9Score(referral)) {
            problems.add("REFERR_09");
        }
        if (rule10LimitAmount(referral)) {
            problems.add("REFERR_10");
        }
        if (rule11FeeAmount(referral)) {
            problems.add("REFERR_11");
        }
        if (rule12Attempts(referral)) {
            problems.add("REFERR_12");
        }
        if (rule13Term(referral)) {
            problems.add("REFERR_13");
        }
        if (rule14Priority(referral)) {
            problems.add("REFERR_14");
        }
        return problems;
    }

    /** REFERR_01: score > 18. */
    boolean rule1Score(Referral referral) {
        return referral.getScore() > 18;
    }

    /** REFERR_02: limitAmount >= 250. */
    boolean rule2LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFERR_03: feeAmount < 1000. */
    boolean rule3FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFERR_04: attempts < 7. */
    boolean rule4Attempts(Referral referral) {
        return referral.getAttempts() < 7;
    }

    /** REFERR_05: term < 18. */
    boolean rule5Term(Referral referral) {
        return referral.getTerm() < 18;
    }

    /** REFERR_06: priority < 35. */
    boolean rule6Priority(Referral referral) {
        return referral.getPriority() < 35;
    }

    /** REFERR_07: ratePercent >= 22.46. */
    boolean rule7RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("22.46")) >= 0;
    }

    /** REFERR_08: amount < 500. */
    boolean rule8Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFERR_09: score < 15. */
    boolean rule9Score(Referral referral) {
        return referral.getScore() < 15;
    }

    /** REFERR_10: limitAmount > 10000. */
    boolean rule10LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFERR_11: feeAmount > 500. */
    boolean rule11FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFERR_12: attempts >= 25. */
    boolean rule12Attempts(Referral referral) {
        return referral.getAttempts() >= 25;
    }

    /** REFERR_13: term >= 24. */
    boolean rule13Term(Referral referral) {
        return referral.getTerm() >= 24;
    }

    /** REFERR_14: priority > 9. */
    boolean rule14Priority(Referral referral) {
        return referral.getPriority() > 9;
    }
}
