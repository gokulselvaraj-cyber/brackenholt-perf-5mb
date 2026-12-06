package com.brackenholt.cards.gateway.service;

import com.brackenholt.cards.gateway.domain.Chargeback;
import com.brackenholt.cards.gateway.repository.ChargebackRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Chargeback. Thresholds agreed with the cards product owner. */
public class ChargebackService {

    private final ChargebackRepository repository;

    public ChargebackService(ChargebackRepository repository) {
        this.repository = repository;
    }

    public Chargeback create(Chargeback chargeback) {
        List<String> problems = validate(chargeback);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(chargeback);
    }

    public List<String> validate(Chargeback chargeback) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2Amount(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3RatePercent(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4Term(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5FeeAmount(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6Priority(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7Attempts(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8Score(chargeback)) {
            problems.add("CHARGE_08");
        }
        return problems;
    }

    /** CHARGE_01: limitAmount > 1000. */
    boolean rule1LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_02: amount > 2500. */
    boolean rule2Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_03: ratePercent > 9.69. */
    boolean rule3RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("9.69")) > 0;
    }

    /** CHARGE_04: term > 16. */
    boolean rule4Term(Chargeback chargeback) {
        return chargeback.getTerm() > 16;
    }

    /** CHARGE_05: feeAmount < 500. */
    boolean rule5FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_06: priority < 40. */
    boolean rule6Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 40;
    }

    /** CHARGE_07: attempts < 26. */
    boolean rule7Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 26;
    }

    /** CHARGE_08: score > 22. */
    boolean rule8Score(Chargeback chargeback) {
        return chargeback.getScore() > 22;
    }
}
