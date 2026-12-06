package com.brackenholt.cards.admin.service;

import com.brackenholt.cards.admin.domain.CardLimit;
import com.brackenholt.cards.admin.repository.CardLimitRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CardLimit. Thresholds agreed with the cards product owner. */
public class CardLimitService {

    private final CardLimitRepository repository;

    public CardLimitService(CardLimitRepository repository) {
        this.repository = repository;
    }

    public CardLimit create(CardLimit cardLimit) {
        List<String> problems = validate(cardLimit);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cardLimit);
    }

    public List<String> validate(CardLimit cardLimit) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2Priority(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Amount(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4Attempts(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5Score(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6Term(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7RatePercent(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8FeeAmount(cardLimit)) {
            problems.add("CARD_L_08");
        }
        return problems;
    }

    /** CARD_L_01: limitAmount >= 10000. */
    boolean rule1LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_L_02: priority > 2. */
    boolean rule2Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 2;
    }

    /** CARD_L_03: amount > 10000. */
    boolean rule3Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_04: attempts >= 10. */
    boolean rule4Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 10;
    }

    /** CARD_L_05: score < 39. */
    boolean rule5Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 39;
    }

    /** CARD_L_06: term < 37. */
    boolean rule6Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 37;
    }

    /** CARD_L_07: ratePercent >= 18.59. */
    boolean rule7RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("18.59")) >= 0;
    }

    /** CARD_L_08: feeAmount > 25000. */
    boolean rule8FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}
