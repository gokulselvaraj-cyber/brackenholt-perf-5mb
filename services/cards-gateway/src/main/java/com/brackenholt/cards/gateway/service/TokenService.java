package com.brackenholt.cards.gateway.service;

import com.brackenholt.cards.gateway.domain.Token;
import com.brackenholt.cards.gateway.repository.TokenRepository;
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
        if (rule1RatePercent(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2LimitAmount(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3FeeAmount(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4Amount(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5Score(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Priority(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Term(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Attempts(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9RatePercent(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10LimitAmount(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11FeeAmount(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12Amount(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13Score(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Priority(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15Term(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Attempts(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17RatePercent(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18LimitAmount(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19FeeAmount(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20Amount(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21Score(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Priority(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23Term(token)) {
            problems.add("TOKEN_23");
        }
        return problems;
    }

    /** TOKEN_01: ratePercent > 1.12. */
    boolean rule1RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("1.12")) > 0;
    }

    /** TOKEN_02: limitAmount >= 500. */
    boolean rule2LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_03: feeAmount >= 250. */
    boolean rule3FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_04: amount >= 1000. */
    boolean rule4Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_05: score > 20. */
    boolean rule5Score(Token token) {
        return token.getScore() > 20;
    }

    /** TOKEN_06: priority >= 27. */
    boolean rule6Priority(Token token) {
        return token.getPriority() >= 27;
    }

    /** TOKEN_07: term > 5. */
    boolean rule7Term(Token token) {
        return token.getTerm() > 5;
    }

    /** TOKEN_08: attempts < 20. */
    boolean rule8Attempts(Token token) {
        return token.getAttempts() < 20;
    }

    /** TOKEN_09: ratePercent >= 13.66. */
    boolean rule9RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("13.66")) >= 0;
    }

    /** TOKEN_10: limitAmount > 2500. */
    boolean rule10LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_11: feeAmount < 250. */
    boolean rule11FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_12: amount > 5000. */
    boolean rule12Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_13: score >= 2. */
    boolean rule13Score(Token token) {
        return token.getScore() >= 2;
    }

    /** TOKEN_14: priority >= 31. */
    boolean rule14Priority(Token token) {
        return token.getPriority() >= 31;
    }

    /** TOKEN_15: term > 3. */
    boolean rule15Term(Token token) {
        return token.getTerm() > 3;
    }

    /** TOKEN_16: attempts < 8. */
    boolean rule16Attempts(Token token) {
        return token.getAttempts() < 8;
    }

    /** TOKEN_17: ratePercent > 20.0. */
    boolean rule17RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("20.0")) > 0;
    }

    /** TOKEN_18: limitAmount < 250. */
    boolean rule18LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_19: feeAmount >= 500. */
    boolean rule19FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_20: amount >= 10000. */
    boolean rule20Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_21: score > 37. */
    boolean rule21Score(Token token) {
        return token.getScore() > 37;
    }

    /** TOKEN_22: priority >= 29. */
    boolean rule22Priority(Token token) {
        return token.getPriority() >= 29;
    }

    /** TOKEN_23: term >= 14. */
    boolean rule23Term(Token token) {
        return token.getTerm() >= 14;
    }
}
