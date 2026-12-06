package com.brackenholt.reporting.worker.service;

import com.brackenholt.reporting.worker.domain.Subscription;
import com.brackenholt.reporting.worker.repository.SubscriptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Subscription. Thresholds agreed with the reporting product owner. */
public class SubscriptionService {

    private final SubscriptionRepository repository;

    public SubscriptionService(SubscriptionRepository repository) {
        this.repository = repository;
    }

    public Subscription create(Subscription subscription) {
        List<String> problems = validate(subscription);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(subscription);
    }

    public List<String> validate(Subscription subscription) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(subscription)) {
            problems.add("SUBSCR_01");
        }
        if (rule2Amount(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Term(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4Score(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5Attempts(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6FeeAmount(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7LimitAmount(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8Priority(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9RatePercent(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10Amount(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Term(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12Score(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13Attempts(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14FeeAmount(subscription)) {
            problems.add("SUBSCR_14");
        }
        return problems;
    }

    /** SUBSCR_01: ratePercent < 7.12. */
    boolean rule1RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("7.12")) < 0;
    }

    /** SUBSCR_02: amount < 5000. */
    boolean rule2Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_03: term >= 21. */
    boolean rule3Term(Subscription subscription) {
        return subscription.getTerm() >= 21;
    }

    /** SUBSCR_04: score > 29. */
    boolean rule4Score(Subscription subscription) {
        return subscription.getScore() > 29;
    }

    /** SUBSCR_05: attempts < 24. */
    boolean rule5Attempts(Subscription subscription) {
        return subscription.getAttempts() < 24;
    }

    /** SUBSCR_06: feeAmount > 500. */
    boolean rule6FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_07: limitAmount >= 5000. */
    boolean rule7LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_08: priority > 29. */
    boolean rule8Priority(Subscription subscription) {
        return subscription.getPriority() > 29;
    }

    /** SUBSCR_09: ratePercent >= 26.37. */
    boolean rule9RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("26.37")) >= 0;
    }

    /** SUBSCR_10: amount < 25000. */
    boolean rule10Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_11: term < 3. */
    boolean rule11Term(Subscription subscription) {
        return subscription.getTerm() < 3;
    }

    /** SUBSCR_12: score >= 11. */
    boolean rule12Score(Subscription subscription) {
        return subscription.getScore() >= 11;
    }

    /** SUBSCR_13: attempts < 12. */
    boolean rule13Attempts(Subscription subscription) {
        return subscription.getAttempts() < 12;
    }

    /** SUBSCR_14: feeAmount < 250. */
    boolean rule14FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }
}
