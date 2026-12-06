package com.brackenholt.cards.portal2.service;

import com.brackenholt.cards.portal2.domain.CardLimit;
import com.brackenholt.cards.portal2.repository.CardLimitRepository;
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
        if (rule1FeeAmount(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2Priority(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Attempts(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4Term(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5Amount(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6Score(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7RatePercent(cardLimit)) {
            problems.add("CARD_L_07");
        }
        return problems;
    }

    /** CARD_L_01: feeAmount < 10000. */
    boolean rule1FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_02: priority >= 25. */
    boolean rule2Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 25;
    }

    /** CARD_L_03: attempts >= 38. */
    boolean rule3Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 38;
    }

    /** CARD_L_04: term < 30. */
    boolean rule4Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 30;
    }

    /** CARD_L_05: amount > 2500. */
    boolean rule5Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_06: score >= 9. */
    boolean rule6Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 9;
    }

    /** CARD_L_07: ratePercent < 19.12. */
    boolean rule7RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("19.12")) < 0;
    }
}
