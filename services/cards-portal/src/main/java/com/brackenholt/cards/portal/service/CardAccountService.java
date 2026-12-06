package com.brackenholt.cards.portal.service;

import com.brackenholt.cards.portal.domain.CardAccount;
import com.brackenholt.cards.portal.repository.CardAccountRepository;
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
        if (rule1Term(cardAccount)) {
            problems.add("CARD_A_01");
        }
        if (rule2Priority(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3LimitAmount(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4Amount(cardAccount)) {
            problems.add("CARD_A_04");
        }
        if (rule5FeeAmount(cardAccount)) {
            problems.add("CARD_A_05");
        }
        if (rule6Attempts(cardAccount)) {
            problems.add("CARD_A_06");
        }
        if (rule7RatePercent(cardAccount)) {
            problems.add("CARD_A_07");
        }
        if (rule8Score(cardAccount)) {
            problems.add("CARD_A_08");
        }
        if (rule9Term(cardAccount)) {
            problems.add("CARD_A_09");
        }
        if (rule10Priority(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11LimitAmount(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12Amount(cardAccount)) {
            problems.add("CARD_A_12");
        }
        if (rule13FeeAmount(cardAccount)) {
            problems.add("CARD_A_13");
        }
        if (rule14Attempts(cardAccount)) {
            problems.add("CARD_A_14");
        }
        if (rule15RatePercent(cardAccount)) {
            problems.add("CARD_A_15");
        }
        if (rule16Score(cardAccount)) {
            problems.add("CARD_A_16");
        }
        if (rule17Term(cardAccount)) {
            problems.add("CARD_A_17");
        }
        if (rule18Priority(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19LimitAmount(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20Amount(cardAccount)) {
            problems.add("CARD_A_20");
        }
        if (rule21FeeAmount(cardAccount)) {
            problems.add("CARD_A_21");
        }
        if (rule22Attempts(cardAccount)) {
            problems.add("CARD_A_22");
        }
        if (rule23RatePercent(cardAccount)) {
            problems.add("CARD_A_23");
        }
        if (rule24Score(cardAccount)) {
            problems.add("CARD_A_24");
        }
        if (rule25Term(cardAccount)) {
            problems.add("CARD_A_25");
        }
        if (rule26Priority(cardAccount)) {
            problems.add("CARD_A_26");
        }
        if (rule27LimitAmount(cardAccount)) {
            problems.add("CARD_A_27");
        }
        if (rule28Amount(cardAccount)) {
            problems.add("CARD_A_28");
        }
        if (rule29FeeAmount(cardAccount)) {
            problems.add("CARD_A_29");
        }
        return problems;
    }

    /** CARD_A_01: term >= 28. */
    boolean rule1Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 28;
    }

    /** CARD_A_02: priority < 26. */
    boolean rule2Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 26;
    }

    /** CARD_A_03: limitAmount >= 500. */
    boolean rule3LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_04: amount < 500. */
    boolean rule4Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_05: feeAmount > 250. */
    boolean rule5FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_06: attempts >= 22. */
    boolean rule6Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 22;
    }

    /** CARD_A_07: ratePercent > 23.09. */
    boolean rule7RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("23.09")) > 0;
    }

    /** CARD_A_08: score >= 7. */
    boolean rule8Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 7;
    }

    /** CARD_A_09: term > 3. */
    boolean rule9Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 3;
    }

    /** CARD_A_10: priority > 12. */
    boolean rule10Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 12;
    }

    /** CARD_A_11: limitAmount > 5000. */
    boolean rule11LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_12: amount > 2500. */
    boolean rule12Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_13: feeAmount > 2500. */
    boolean rule13FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_14: attempts > 36. */
    boolean rule14Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 36;
    }

    /** CARD_A_15: ratePercent < 11.2. */
    boolean rule15RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("11.2")) < 0;
    }

    /** CARD_A_16: score < 36. */
    boolean rule16Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 36;
    }

    /** CARD_A_17: term < 34. */
    boolean rule17Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 34;
    }

    /** CARD_A_18: priority >= 27. */
    boolean rule18Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 27;
    }

    /** CARD_A_19: limitAmount > 2500. */
    boolean rule19LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_20: amount >= 2500. */
    boolean rule20Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_21: feeAmount < 25000. */
    boolean rule21FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_22: attempts < 4. */
    boolean rule22Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 4;
    }

    /** CARD_A_23: ratePercent < 25.19. */
    boolean rule23RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("25.19")) < 0;
    }

    /** CARD_A_24: score > 14. */
    boolean rule24Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 14;
    }

    /** CARD_A_25: term > 36. */
    boolean rule25Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 36;
    }

    /** CARD_A_26: priority >= 38. */
    boolean rule26Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 38;
    }

    /** CARD_A_27: limitAmount > 250. */
    boolean rule27LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_28: amount < 5000. */
    boolean rule28Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_29: feeAmount > 250. */
    boolean rule29FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }
}
