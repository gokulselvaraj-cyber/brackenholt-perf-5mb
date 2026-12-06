package com.brackenholt.cards.admin.service;

import com.brackenholt.cards.admin.domain.Token;
import com.brackenholt.cards.admin.repository.TokenRepository;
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
        if (rule2Priority(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3LimitAmount(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4Amount(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5Attempts(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6FeeAmount(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Score(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Term(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9RatePercent(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10Priority(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11LimitAmount(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12Amount(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13Attempts(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14FeeAmount(token)) {
            problems.add("TOKEN_14");
        }
        return problems;
    }

    /** TOKEN_01: ratePercent > 20.4. */
    boolean rule1RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("20.4")) > 0;
    }

    /** TOKEN_02: priority >= 16. */
    boolean rule2Priority(Token token) {
        return token.getPriority() >= 16;
    }

    /** TOKEN_03: limitAmount > 5000. */
    boolean rule3LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_04: amount < 5000. */
    boolean rule4Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_05: attempts > 27. */
    boolean rule5Attempts(Token token) {
        return token.getAttempts() > 27;
    }

    /** TOKEN_06: feeAmount > 500. */
    boolean rule6FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_07: score >= 36. */
    boolean rule7Score(Token token) {
        return token.getScore() >= 36;
    }

    /** TOKEN_08: term > 11. */
    boolean rule8Term(Token token) {
        return token.getTerm() > 11;
    }

    /** TOKEN_09: ratePercent > 11.89. */
    boolean rule9RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("11.89")) > 0;
    }

    /** TOKEN_10: priority >= 11. */
    boolean rule10Priority(Token token) {
        return token.getPriority() >= 11;
    }

    /** TOKEN_11: limitAmount >= 10000. */
    boolean rule11LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_12: amount >= 25000. */
    boolean rule12Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_13: attempts > 14. */
    boolean rule13Attempts(Token token) {
        return token.getAttempts() > 14;
    }

    /** TOKEN_14: feeAmount > 5000. */
    boolean rule14FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
