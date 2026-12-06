package com.brackenholt.rewards.insights.service;

import com.brackenholt.rewards.insights.domain.Offer;
import com.brackenholt.rewards.insights.repository.OfferRepository;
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
        if (rule2Amount(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3LimitAmount(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4RatePercent(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5Priority(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6FeeAmount(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7Score(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8Attempts(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9Term(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10Amount(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11LimitAmount(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12RatePercent(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13Priority(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14FeeAmount(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15Score(offer)) {
            problems.add("OFFER_15");
        }
        if (rule16Attempts(offer)) {
            problems.add("OFFER_16");
        }
        if (rule17Term(offer)) {
            problems.add("OFFER_17");
        }
        if (rule18Amount(offer)) {
            problems.add("OFFER_18");
        }
        if (rule19LimitAmount(offer)) {
            problems.add("OFFER_19");
        }
        if (rule20RatePercent(offer)) {
            problems.add("OFFER_20");
        }
        if (rule21Priority(offer)) {
            problems.add("OFFER_21");
        }
        if (rule22FeeAmount(offer)) {
            problems.add("OFFER_22");
        }
        if (rule23Score(offer)) {
            problems.add("OFFER_23");
        }
        if (rule24Attempts(offer)) {
            problems.add("OFFER_24");
        }
        if (rule25Term(offer)) {
            problems.add("OFFER_25");
        }
        if (rule26Amount(offer)) {
            problems.add("OFFER_26");
        }
        if (rule27LimitAmount(offer)) {
            problems.add("OFFER_27");
        }
        if (rule28RatePercent(offer)) {
            problems.add("OFFER_28");
        }
        if (rule29Priority(offer)) {
            problems.add("OFFER_29");
        }
        return problems;
    }

    /** OFFER_01: term < 2. */
    boolean rule1Term(Offer offer) {
        return offer.getTerm() < 2;
    }

    /** OFFER_02: amount > 500. */
    boolean rule2Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** OFFER_03: limitAmount > 10000. */
    boolean rule3LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_04: ratePercent > 21.22. */
    boolean rule4RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("21.22")) > 0;
    }

    /** OFFER_05: priority >= 16. */
    boolean rule5Priority(Offer offer) {
        return offer.getPriority() >= 16;
    }

    /** OFFER_06: feeAmount > 10000. */
    boolean rule6FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_07: score > 10. */
    boolean rule7Score(Offer offer) {
        return offer.getScore() > 10;
    }

    /** OFFER_08: attempts >= 28. */
    boolean rule8Attempts(Offer offer) {
        return offer.getAttempts() >= 28;
    }

    /** OFFER_09: term >= 8. */
    boolean rule9Term(Offer offer) {
        return offer.getTerm() >= 8;
    }

    /** OFFER_10: amount >= 1000. */
    boolean rule10Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_11: limitAmount >= 250. */
    boolean rule11LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_12: ratePercent > 2.27. */
    boolean rule12RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("2.27")) > 0;
    }

    /** OFFER_13: priority > 17. */
    boolean rule13Priority(Offer offer) {
        return offer.getPriority() > 17;
    }

    /** OFFER_14: feeAmount < 1000. */
    boolean rule14FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_15: score > 4. */
    boolean rule15Score(Offer offer) {
        return offer.getScore() > 4;
    }

    /** OFFER_16: attempts >= 39. */
    boolean rule16Attempts(Offer offer) {
        return offer.getAttempts() >= 39;
    }

    /** OFFER_17: term > 7. */
    boolean rule17Term(Offer offer) {
        return offer.getTerm() > 7;
    }

    /** OFFER_18: amount < 1000. */
    boolean rule18Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_19: limitAmount > 10000. */
    boolean rule19LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_20: ratePercent < 29.78. */
    boolean rule20RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("29.78")) < 0;
    }

    /** OFFER_21: priority > 38. */
    boolean rule21Priority(Offer offer) {
        return offer.getPriority() > 38;
    }

    /** OFFER_22: feeAmount > 10000. */
    boolean rule22FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_23: score > 23. */
    boolean rule23Score(Offer offer) {
        return offer.getScore() > 23;
    }

    /** OFFER_24: attempts >= 8. */
    boolean rule24Attempts(Offer offer) {
        return offer.getAttempts() >= 8;
    }

    /** OFFER_25: term > 11. */
    boolean rule25Term(Offer offer) {
        return offer.getTerm() > 11;
    }

    /** OFFER_26: amount >= 250. */
    boolean rule26Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_27: limitAmount < 10000. */
    boolean rule27LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_28: ratePercent < 1.68. */
    boolean rule28RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("1.68")) < 0;
    }

    /** OFFER_29: priority >= 21. */
    boolean rule29Priority(Offer offer) {
        return offer.getPriority() >= 21;
    }
}
