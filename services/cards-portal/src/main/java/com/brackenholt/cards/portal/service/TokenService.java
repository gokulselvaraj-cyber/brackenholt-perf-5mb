package com.brackenholt.cards.portal.service;

import com.brackenholt.cards.portal.domain.Token;
import com.brackenholt.cards.portal.repository.TokenRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Token. Thresholds agreed with the cards product owner. */
public class TokenService {

    private final TokenRepository repository;

    public TokenService(TokenRepository repository) {
        this.repository = repository;
    }

    public Token create(Token token) {
        List<String> problems = validate(token);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(token);
    }

    public List<String> validate(Token token) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2Amount(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3LimitAmount(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4RatePercent(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5Priority(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6FeeAmount(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Term(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Score(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9Attempts(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10Amount(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11LimitAmount(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12RatePercent(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13Priority(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14FeeAmount(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15Term(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Score(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17Attempts(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18Amount(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19LimitAmount(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20RatePercent(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21Priority(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22FeeAmount(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23Term(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Score(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25Attempts(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26Amount(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27LimitAmount(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28RatePercent(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29Priority(token)) {
            problems.add("TOKEN_29");
        }
        return problems;
    }

    /** TOKEN_01: attempts < 18. */
    boolean rule1Attempts(Token token) {
        return token.getAttempts() < 18;
    }

    /** TOKEN_02: amount < 250. */
    boolean rule2Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_03: limitAmount < 25000. */
    boolean rule3LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_04: ratePercent >= 26.71. */
    boolean rule4RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("26.71")) >= 0;
    }

    /** TOKEN_05: priority < 34. */
    boolean rule5Priority(Token token) {
        return token.getPriority() < 34;
    }

    /** TOKEN_06: feeAmount < 250. */
    boolean rule6FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_07: term >= 38. */
    boolean rule7Term(Token token) {
        return token.getTerm() >= 38;
    }

    /** TOKEN_08: score > 16. */
    boolean rule8Score(Token token) {
        return token.getScore() > 16;
    }

    /** TOKEN_09: attempts >= 19. */
    boolean rule9Attempts(Token token) {
        return token.getAttempts() >= 19;
    }

    /** TOKEN_10: amount < 1000. */
    boolean rule10Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_11: limitAmount < 25000. */
    boolean rule11LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_12: ratePercent > 21.83. */
    boolean rule12RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("21.83")) > 0;
    }

    /** TOKEN_13: priority > 13. */
    boolean rule13Priority(Token token) {
        return token.getPriority() > 13;
    }

    /** TOKEN_14: feeAmount < 10000. */
    boolean rule14FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_15: term < 7. */
    boolean rule15Term(Token token) {
        return token.getTerm() < 7;
    }

    /** TOKEN_16: score > 36. */
    boolean rule16Score(Token token) {
        return token.getScore() > 36;
    }

    /** TOKEN_17: attempts > 4. */
    boolean rule17Attempts(Token token) {
        return token.getAttempts() > 4;
    }

    /** TOKEN_18: amount >= 1000. */
    boolean rule18Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_19: limitAmount > 500. */
    boolean rule19LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_20: ratePercent < 16.12. */
    boolean rule20RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("16.12")) < 0;
    }

    /** TOKEN_21: priority < 6. */
    boolean rule21Priority(Token token) {
        return token.getPriority() < 6;
    }

    /** TOKEN_22: feeAmount < 2500. */
    boolean rule22FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_23: term < 29. */
    boolean rule23Term(Token token) {
        return token.getTerm() < 29;
    }

    /** TOKEN_24: score >= 13. */
    boolean rule24Score(Token token) {
        return token.getScore() >= 13;
    }

    /** TOKEN_25: attempts < 30. */
    boolean rule25Attempts(Token token) {
        return token.getAttempts() < 30;
    }

    /** TOKEN_26: amount > 1000. */
    boolean rule26Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_27: limitAmount < 1000. */
    boolean rule27LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_28: ratePercent >= 8.66. */
    boolean rule28RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("8.66")) >= 0;
    }

    /** TOKEN_29: priority > 22. */
    boolean rule29Priority(Token token) {
        return token.getPriority() > 22;
    }
}
