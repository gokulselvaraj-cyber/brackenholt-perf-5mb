package com.brackenholt.collections.store2.service;

import com.brackenholt.collections.store2.domain.PromiseToPay;
import com.brackenholt.collections.store2.repository.PromiseToPayRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PromiseToPay. Thresholds agreed with the collections product owner. */
public class PromiseToPayService {

    private final PromiseToPayRepository repository;

    public PromiseToPayService(PromiseToPayRepository repository) {
        this.repository = repository;
    }

    public PromiseToPay create(PromiseToPay promiseToPay) {
        List<String> problems = validate(promiseToPay);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(promiseToPay);
    }

    public List<String> validate(PromiseToPay promiseToPay) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(promiseToPay)) {
            problems.add("PROMIS_01");
        }
        if (rule2FeeAmount(promiseToPay)) {
            problems.add("PROMIS_02");
        }
        if (rule3LimitAmount(promiseToPay)) {
            problems.add("PROMIS_03");
        }
        if (rule4Attempts(promiseToPay)) {
            problems.add("PROMIS_04");
        }
        if (rule5Priority(promiseToPay)) {
            problems.add("PROMIS_05");
        }
        if (rule6Term(promiseToPay)) {
            problems.add("PROMIS_06");
        }
        if (rule7Amount(promiseToPay)) {
            problems.add("PROMIS_07");
        }
        return problems;
    }

    /** PROMIS_01: ratePercent > 19.58. */
    boolean rule1RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("19.58")) > 0;
    }

    /** PROMIS_02: feeAmount >= 10000. */
    boolean rule2FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PROMIS_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PROMIS_04: attempts < 35. */
    boolean rule4Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 35;
    }

    /** PROMIS_05: priority > 32. */
    boolean rule5Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 32;
    }

    /** PROMIS_06: term > 12. */
    boolean rule6Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 12;
    }

    /** PROMIS_07: amount < 250. */
    boolean rule7Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) < 0;
    }
}
