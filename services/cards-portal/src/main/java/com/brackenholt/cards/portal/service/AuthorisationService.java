package com.brackenholt.cards.portal.service;

import com.brackenholt.cards.portal.domain.Authorisation;
import com.brackenholt.cards.portal.repository.AuthorisationRepository;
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
        if (rule1Term(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2FeeAmount(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3LimitAmount(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4Attempts(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5RatePercent(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Priority(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7Amount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Score(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9Term(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10FeeAmount(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11LimitAmount(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12Attempts(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13RatePercent(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Priority(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15Amount(authorisation)) {
            problems.add("AUTHOR_15");
        }
        return problems;
    }

    /** AUTHOR_01: term >= 29. */
    boolean rule1Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 29;
    }

    /** AUTHOR_02: feeAmount > 10000. */
    boolean rule2FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_03: limitAmount > 25000. */
    boolean rule3LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_04: attempts < 13. */
    boolean rule4Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 13;
    }

    /** AUTHOR_05: ratePercent < 26.1. */
    boolean rule5RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("26.1")) < 0;
    }

    /** AUTHOR_06: priority >= 2. */
    boolean rule6Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 2;
    }

    /** AUTHOR_07: amount > 250. */
    boolean rule7Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_08: score > 35. */
    boolean rule8Score(Authorisation authorisation) {
        return authorisation.getScore() > 35;
    }

    /** AUTHOR_09: term >= 25. */
    boolean rule9Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 25;
    }

    /** AUTHOR_10: feeAmount > 5000. */
    boolean rule10FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_11: limitAmount > 2500. */
    boolean rule11LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_12: attempts >= 9. */
    boolean rule12Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 9;
    }

    /** AUTHOR_13: ratePercent > 26.3. */
    boolean rule13RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("26.3")) > 0;
    }

    /** AUTHOR_14: priority > 28. */
    boolean rule14Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 28;
    }

    /** AUTHOR_15: amount >= 250. */
    boolean rule15Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
