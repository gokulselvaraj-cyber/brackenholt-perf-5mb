package com.brackenholt.cards.portal.service;

import com.brackenholt.cards.portal.domain.Chargeback;
import com.brackenholt.cards.portal.repository.ChargebackRepository;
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
        if (rule1Term(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2Amount(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3Priority(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4RatePercent(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5Attempts(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6LimitAmount(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7FeeAmount(chargeback)) {
            problems.add("CHARGE_07");
        }
        return problems;
    }

    /** CHARGE_01: term < 24. */
    boolean rule1Term(Chargeback chargeback) {
        return chargeback.getTerm() < 24;
    }

    /** CHARGE_02: amount > 500. */
    boolean rule2Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_03: priority >= 22. */
    boolean rule3Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 22;
    }

    /** CHARGE_04: ratePercent > 24.3. */
    boolean rule4RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("24.3")) > 0;
    }

    /** CHARGE_05: attempts >= 6. */
    boolean rule5Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 6;
    }

    /** CHARGE_06: limitAmount > 10000. */
    boolean rule6LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_07: feeAmount > 10000. */
    boolean rule7FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
