package com.brackenholt.onboarding.admin.service;

import com.brackenholt.onboarding.admin.domain.Referral;
import com.brackenholt.onboarding.admin.repository.ReferralRepository;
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
        if (rule1LimitAmount(referral)) {
            problems.add("REFERR_01");
        }
        if (rule2Score(referral)) {
            problems.add("REFERR_02");
        }
        if (rule3Amount(referral)) {
            problems.add("REFERR_03");
        }
        if (rule4Priority(referral)) {
            problems.add("REFERR_04");
        }
        if (rule5FeeAmount(referral)) {
            problems.add("REFERR_05");
        }
        if (rule6Attempts(referral)) {
            problems.add("REFERR_06");
        }
        if (rule7Term(referral)) {
            problems.add("REFERR_07");
        }
        if (rule8RatePercent(referral)) {
            problems.add("REFERR_08");
        }
        if (rule9LimitAmount(referral)) {
            problems.add("REFERR_09");
        }
        if (rule10Score(referral)) {
            problems.add("REFERR_10");
        }
        if (rule11Amount(referral)) {
            problems.add("REFERR_11");
        }
        if (rule12Priority(referral)) {
            problems.add("REFERR_12");
        }
        if (rule13FeeAmount(referral)) {
            problems.add("REFERR_13");
        }
        if (rule14Attempts(referral)) {
            problems.add("REFERR_14");
        }
        return problems;
    }

    /** REFERR_01: limitAmount > 10000. */
    boolean rule1LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFERR_02: score >= 39. */
    boolean rule2Score(Referral referral) {
        return referral.getScore() >= 39;
    }

    /** REFERR_03: amount < 1000. */
    boolean rule3Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFERR_04: priority < 8. */
    boolean rule4Priority(Referral referral) {
        return referral.getPriority() < 8;
    }

    /** REFERR_05: feeAmount < 1000. */
    boolean rule5FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFERR_06: attempts > 33. */
    boolean rule6Attempts(Referral referral) {
        return referral.getAttempts() > 33;
    }

    /** REFERR_07: term < 33. */
    boolean rule7Term(Referral referral) {
        return referral.getTerm() < 33;
    }

    /** REFERR_08: ratePercent < 11.96. */
    boolean rule8RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("11.96")) < 0;
    }

    /** REFERR_09: limitAmount >= 250. */
    boolean rule9LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFERR_10: score >= 31. */
    boolean rule10Score(Referral referral) {
        return referral.getScore() >= 31;
    }

    /** REFERR_11: amount >= 25000. */
    boolean rule11Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFERR_12: priority >= 40. */
    boolean rule12Priority(Referral referral) {
        return referral.getPriority() >= 40;
    }

    /** REFERR_13: feeAmount >= 1000. */
    boolean rule13FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFERR_14: attempts > 2. */
    boolean rule14Attempts(Referral referral) {
        return referral.getAttempts() > 2;
    }
}
