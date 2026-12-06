package com.brackenholt.cards.gateway.service;

import com.brackenholt.cards.gateway.domain.CardAccount;
import com.brackenholt.cards.gateway.repository.CardAccountRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CardAccount. Thresholds agreed with the cards product owner. */
public class CardAccountService {

    private final CardAccountRepository repository;

    public CardAccountService(CardAccountRepository repository) {
        this.repository = repository;
    }

    public CardAccount create(CardAccount cardAccount) {
        List<String> problems = validate(cardAccount);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cardAccount);
    }

    public List<String> validate(CardAccount cardAccount) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(cardAccount)) {
            problems.add("CARD_A_01");
        }
        if (rule2Score(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3Amount(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4FeeAmount(cardAccount)) {
            problems.add("CARD_A_04");
        }
        if (rule5Priority(cardAccount)) {
            problems.add("CARD_A_05");
        }
        if (rule6LimitAmount(cardAccount)) {
            problems.add("CARD_A_06");
        }
        if (rule7Attempts(cardAccount)) {
            problems.add("CARD_A_07");
        }
        if (rule8Term(cardAccount)) {
            problems.add("CARD_A_08");
        }
        if (rule9RatePercent(cardAccount)) {
            problems.add("CARD_A_09");
        }
        if (rule10Score(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11Amount(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12FeeAmount(cardAccount)) {
            problems.add("CARD_A_12");
        }
        if (rule13Priority(cardAccount)) {
            problems.add("CARD_A_13");
        }
        if (rule14LimitAmount(cardAccount)) {
            problems.add("CARD_A_14");
        }
        if (rule15Attempts(cardAccount)) {
            problems.add("CARD_A_15");
        }
        if (rule16Term(cardAccount)) {
            problems.add("CARD_A_16");
        }
        if (rule17RatePercent(cardAccount)) {
            problems.add("CARD_A_17");
        }
        if (rule18Score(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19Amount(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20FeeAmount(cardAccount)) {
            problems.add("CARD_A_20");
        }
        if (rule21Priority(cardAccount)) {
            problems.add("CARD_A_21");
        }
        if (rule22LimitAmount(cardAccount)) {
            problems.add("CARD_A_22");
        }
        return problems;
    }

    /** CARD_A_01: ratePercent < 11.47. */
    boolean rule1RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("11.47")) < 0;
    }

    /** CARD_A_02: score >= 12. */
    boolean rule2Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 12;
    }

    /** CARD_A_03: amount < 250. */
    boolean rule3Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_A_04: feeAmount < 10000. */
    boolean rule4FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_05: priority < 21. */
    boolean rule5Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 21;
    }

    /** CARD_A_06: limitAmount >= 2500. */
    boolean rule6LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_07: attempts < 14. */
    boolean rule7Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 14;
    }

    /** CARD_A_08: term < 11. */
    boolean rule8Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 11;
    }

    /** CARD_A_09: ratePercent > 1.06. */
    boolean rule9RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("1.06")) > 0;
    }

    /** CARD_A_10: score > 21. */
    boolean rule10Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 21;
    }

    /** CARD_A_11: amount >= 2500. */
    boolean rule11Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_12: feeAmount < 500. */
    boolean rule12FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_13: priority < 23. */
    boolean rule13Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 23;
    }

    /** CARD_A_14: limitAmount > 1000. */
    boolean rule14LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_15: attempts >= 34. */
    boolean rule15Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 34;
    }

    /** CARD_A_16: term > 29. */
    boolean rule16Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 29;
    }

    /** CARD_A_17: ratePercent >= 11.43. */
    boolean rule17RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("11.43")) >= 0;
    }

    /** CARD_A_18: score < 29. */
    boolean rule18Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 29;
    }

    /** CARD_A_19: amount < 250. */
    boolean rule19Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_A_20: feeAmount >= 250. */
    boolean rule20FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_21: priority < 34. */
    boolean rule21Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 34;
    }

    /** CARD_A_22: limitAmount > 25000. */
    boolean rule22LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}
