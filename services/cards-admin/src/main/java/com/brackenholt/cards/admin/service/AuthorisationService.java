package com.brackenholt.cards.admin.service;

import com.brackenholt.cards.admin.domain.Authorisation;
import com.brackenholt.cards.admin.repository.AuthorisationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Authorisation. Thresholds agreed with the cards product owner. */
public class AuthorisationService {

    private final AuthorisationRepository repository;

    public AuthorisationService(AuthorisationRepository repository) {
        this.repository = repository;
    }

    public Authorisation create(Authorisation authorisation) {
        List<String> problems = validate(authorisation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(authorisation);
    }

    public List<String> validate(Authorisation authorisation) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2Amount(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3Term(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4LimitAmount(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Priority(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Attempts(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7FeeAmount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8RatePercent(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9Score(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10Amount(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11Term(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12LimitAmount(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Priority(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Attempts(authorisation)) {
            problems.add("AUTHOR_14");
        }
        return problems;
    }

    /** AUTHOR_01: score >= 40. */
    boolean rule1Score(Authorisation authorisation) {
        return authorisation.getScore() >= 40;
    }

    /** AUTHOR_02: amount >= 25000. */
    boolean rule2Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_03: term > 39. */
    boolean rule3Term(Authorisation authorisation) {
        return authorisation.getTerm() > 39;
    }

    /** AUTHOR_04: limitAmount < 1000. */
    boolean rule4LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_05: priority < 33. */
    boolean rule5Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 33;
    }

    /** AUTHOR_06: attempts >= 36. */
    boolean rule6Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 36;
    }

    /** AUTHOR_07: feeAmount >= 10000. */
    boolean rule7FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_08: ratePercent > 4.39. */
    boolean rule8RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("4.39")) > 0;
    }

    /** AUTHOR_09: score >= 24. */
    boolean rule9Score(Authorisation authorisation) {
        return authorisation.getScore() >= 24;
    }

    /** AUTHOR_10: amount > 25000. */
    boolean rule10Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_11: term > 26. */
    boolean rule11Term(Authorisation authorisation) {
        return authorisation.getTerm() > 26;
    }

    /** AUTHOR_12: limitAmount >= 1000. */
    boolean rule12LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_13: priority >= 27. */
    boolean rule13Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 27;
    }

    /** AUTHOR_14: attempts > 13. */
    boolean rule14Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 13;
    }
}
