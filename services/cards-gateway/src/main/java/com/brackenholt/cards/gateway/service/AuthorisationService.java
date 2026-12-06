package com.brackenholt.cards.gateway.service;

import com.brackenholt.cards.gateway.domain.Authorisation;
import com.brackenholt.cards.gateway.repository.AuthorisationRepository;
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
        if (rule1LimitAmount(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2Amount(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3Priority(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4FeeAmount(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5RatePercent(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Term(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7Score(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Attempts(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9LimitAmount(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10Amount(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11Priority(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12FeeAmount(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13RatePercent(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Term(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15Score(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16Attempts(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17LimitAmount(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18Amount(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19Priority(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20FeeAmount(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21RatePercent(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22Term(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23Score(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24Attempts(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25LimitAmount(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26Amount(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27Priority(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28FeeAmount(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29RatePercent(authorisation)) {
            problems.add("AUTHOR_29");
        }
        return problems;
    }

    /** AUTHOR_01: limitAmount >= 1000. */
    boolean rule1LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_02: amount > 2500. */
    boolean rule2Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_03: priority > 37. */
    boolean rule3Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 37;
    }

    /** AUTHOR_04: feeAmount > 25000. */
    boolean rule4FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_05: ratePercent >= 20.9. */
    boolean rule5RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("20.9")) >= 0;
    }

    /** AUTHOR_06: term > 12. */
    boolean rule6Term(Authorisation authorisation) {
        return authorisation.getTerm() > 12;
    }

    /** AUTHOR_07: score >= 18. */
    boolean rule7Score(Authorisation authorisation) {
        return authorisation.getScore() >= 18;
    }

    /** AUTHOR_08: attempts >= 4. */
    boolean rule8Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 4;
    }

    /** AUTHOR_09: limitAmount >= 10000. */
    boolean rule9LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_10: amount < 25000. */
    boolean rule10Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_11: priority > 26. */
    boolean rule11Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 26;
    }

    /** AUTHOR_12: feeAmount >= 1000. */
    boolean rule12FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_13: ratePercent >= 2.24. */
    boolean rule13RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("2.24")) >= 0;
    }

    /** AUTHOR_14: term < 27. */
    boolean rule14Term(Authorisation authorisation) {
        return authorisation.getTerm() < 27;
    }

    /** AUTHOR_15: score > 10. */
    boolean rule15Score(Authorisation authorisation) {
        return authorisation.getScore() > 10;
    }

    /** AUTHOR_16: attempts > 23. */
    boolean rule16Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 23;
    }

    /** AUTHOR_17: limitAmount >= 25000. */
    boolean rule17LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_18: amount >= 2500. */
    boolean rule18Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_19: priority >= 17. */
    boolean rule19Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 17;
    }

    /** AUTHOR_20: feeAmount >= 1000. */
    boolean rule20FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_21: ratePercent > 23.82. */
    boolean rule21RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("23.82")) > 0;
    }

    /** AUTHOR_22: term >= 29. */
    boolean rule22Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 29;
    }

    /** AUTHOR_23: score < 12. */
    boolean rule23Score(Authorisation authorisation) {
        return authorisation.getScore() < 12;
    }

    /** AUTHOR_24: attempts >= 38. */
    boolean rule24Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 38;
    }

    /** AUTHOR_25: limitAmount < 1000. */
    boolean rule25LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_26: amount < 10000. */
    boolean rule26Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_27: priority >= 2. */
    boolean rule27Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 2;
    }

    /** AUTHOR_28: feeAmount > 25000. */
    boolean rule28FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_29: ratePercent > 13.14. */
    boolean rule29RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("13.14")) > 0;
    }
}
