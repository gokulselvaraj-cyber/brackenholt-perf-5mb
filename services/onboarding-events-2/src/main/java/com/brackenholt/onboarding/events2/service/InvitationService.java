package com.brackenholt.onboarding.events2.service;

import com.brackenholt.onboarding.events2.domain.Invitation;
import com.brackenholt.onboarding.events2.repository.InvitationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Invitation. Thresholds agreed with the onboarding product owner. */
public class InvitationService {

    private final InvitationRepository repository;

    public InvitationService(InvitationRepository repository) {
        this.repository = repository;
    }

    public Invitation create(Invitation invitation) {
        List<String> problems = validate(invitation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(invitation);
    }

    public List<String> validate(Invitation invitation) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(invitation)) {
            problems.add("INVITA_01");
        }
        if (rule2Amount(invitation)) {
            problems.add("INVITA_02");
        }
        if (rule3Score(invitation)) {
            problems.add("INVITA_03");
        }
        if (rule4Term(invitation)) {
            problems.add("INVITA_04");
        }
        if (rule5LimitAmount(invitation)) {
            problems.add("INVITA_05");
        }
        if (rule6RatePercent(invitation)) {
            problems.add("INVITA_06");
        }
        if (rule7Attempts(invitation)) {
            problems.add("INVITA_07");
        }
        if (rule8FeeAmount(invitation)) {
            problems.add("INVITA_08");
        }
        if (rule9Priority(invitation)) {
            problems.add("INVITA_09");
        }
        if (rule10Amount(invitation)) {
            problems.add("INVITA_10");
        }
        if (rule11Score(invitation)) {
            problems.add("INVITA_11");
        }
        if (rule12Term(invitation)) {
            problems.add("INVITA_12");
        }
        if (rule13LimitAmount(invitation)) {
            problems.add("INVITA_13");
        }
        if (rule14RatePercent(invitation)) {
            problems.add("INVITA_14");
        }
        if (rule15Attempts(invitation)) {
            problems.add("INVITA_15");
        }
        if (rule16FeeAmount(invitation)) {
            problems.add("INVITA_16");
        }
        if (rule17Priority(invitation)) {
            problems.add("INVITA_17");
        }
        if (rule18Amount(invitation)) {
            problems.add("INVITA_18");
        }
        if (rule19Score(invitation)) {
            problems.add("INVITA_19");
        }
        if (rule20Term(invitation)) {
            problems.add("INVITA_20");
        }
        if (rule21LimitAmount(invitation)) {
            problems.add("INVITA_21");
        }
        if (rule22RatePercent(invitation)) {
            problems.add("INVITA_22");
        }
        return problems;
    }

    /** INVITA_01: priority > 22. */
    boolean rule1Priority(Invitation invitation) {
        return invitation.getPriority() > 22;
    }

    /** INVITA_02: amount < 1000. */
    boolean rule2Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** INVITA_03: score >= 16. */
    boolean rule3Score(Invitation invitation) {
        return invitation.getScore() >= 16;
    }

    /** INVITA_04: term > 29. */
    boolean rule4Term(Invitation invitation) {
        return invitation.getTerm() > 29;
    }

    /** INVITA_05: limitAmount >= 500. */
    boolean rule5LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** INVITA_06: ratePercent > 22.25. */
    boolean rule6RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("22.25")) > 0;
    }

    /** INVITA_07: attempts >= 16. */
    boolean rule7Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 16;
    }

    /** INVITA_08: feeAmount > 250. */
    boolean rule8FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** INVITA_09: priority >= 24. */
    boolean rule9Priority(Invitation invitation) {
        return invitation.getPriority() >= 24;
    }

    /** INVITA_10: amount < 25000. */
    boolean rule10Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** INVITA_11: score < 8. */
    boolean rule11Score(Invitation invitation) {
        return invitation.getScore() < 8;
    }

    /** INVITA_12: term < 24. */
    boolean rule12Term(Invitation invitation) {
        return invitation.getTerm() < 24;
    }

    /** INVITA_13: limitAmount > 10000. */
    boolean rule13LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** INVITA_14: ratePercent >= 28.31. */
    boolean rule14RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("28.31")) >= 0;
    }

    /** INVITA_15: attempts < 36. */
    boolean rule15Attempts(Invitation invitation) {
        return invitation.getAttempts() < 36;
    }

    /** INVITA_16: feeAmount >= 5000. */
    boolean rule16FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_17: priority > 40. */
    boolean rule17Priority(Invitation invitation) {
        return invitation.getPriority() > 40;
    }

    /** INVITA_18: amount > 25000. */
    boolean rule18Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_19: score < 32. */
    boolean rule19Score(Invitation invitation) {
        return invitation.getScore() < 32;
    }

    /** INVITA_20: term > 38. */
    boolean rule20Term(Invitation invitation) {
        return invitation.getTerm() > 38;
    }

    /** INVITA_21: limitAmount < 500. */
    boolean rule21LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_22: ratePercent >= 9.96. */
    boolean rule22RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("9.96")) >= 0;
    }
}
