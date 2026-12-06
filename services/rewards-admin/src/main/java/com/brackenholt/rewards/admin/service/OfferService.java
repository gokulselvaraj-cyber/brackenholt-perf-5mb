package com.brackenholt.rewards.admin.service;

import com.brackenholt.rewards.admin.domain.Offer;
import com.brackenholt.rewards.admin.repository.OfferRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Offer. Thresholds agreed with the rewards product owner. */
public class OfferService {

    private final OfferRepository repository;

    public OfferService(OfferRepository repository) {
        this.repository = repository;
    }

    public Offer create(Offer offer) {
        List<String> problems = validate(offer);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(offer);
    }

    public List<String> validate(Offer offer) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(offer)) {
            problems.add("OFFER_01");
        }
        if (rule2Priority(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3LimitAmount(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4Score(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5FeeAmount(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6Amount(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7Attempts(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8RatePercent(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9Term(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10Priority(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11LimitAmount(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12Score(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13FeeAmount(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14Amount(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15Attempts(offer)) {
            problems.add("OFFER_15");
        }
        return problems;
    }

    /** OFFER_01: term > 14. */
    boolean rule1Term(Offer offer) {
        return offer.getTerm() > 14;
    }

    /** OFFER_02: priority < 35. */
    boolean rule2Priority(Offer offer) {
        return offer.getPriority() < 35;
    }

    /** OFFER_03: limitAmount < 25000. */
    boolean rule3LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_04: score >= 23. */
    boolean rule4Score(Offer offer) {
        return offer.getScore() >= 23;
    }

    /** OFFER_05: feeAmount < 10000. */
    boolean rule5FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_06: amount > 5000. */
    boolean rule6Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_07: attempts < 35. */
    boolean rule7Attempts(Offer offer) {
        return offer.getAttempts() < 35;
    }

    /** OFFER_08: ratePercent >= 21.6. */
    boolean rule8RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("21.6")) >= 0;
    }

    /** OFFER_09: term >= 2. */
    boolean rule9Term(Offer offer) {
        return offer.getTerm() >= 2;
    }

    /** OFFER_10: priority < 25. */
    boolean rule10Priority(Offer offer) {
        return offer.getPriority() < 25;
    }

    /** OFFER_11: limitAmount < 250. */
    boolean rule11LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_12: score >= 39. */
    boolean rule12Score(Offer offer) {
        return offer.getScore() >= 39;
    }

    /** OFFER_13: feeAmount < 500. */
    boolean rule13FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_14: amount > 10000. */
    boolean rule14Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_15: attempts > 34. */
    boolean rule15Attempts(Offer offer) {
        return offer.getAttempts() > 34;
    }
}
