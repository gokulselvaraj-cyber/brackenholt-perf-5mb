package com.brackenholt.reporting.worker2.service;

import com.brackenholt.reporting.worker2.domain.Subscription;
import com.brackenholt.reporting.worker2.repository.SubscriptionRepository;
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
        if (rule1FeeAmount(subscription)) {
            problems.add("SUBSCR_01");
        }
        if (rule2Attempts(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Priority(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4LimitAmount(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5Score(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6Term(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7Amount(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8RatePercent(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9FeeAmount(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10Attempts(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Priority(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12LimitAmount(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13Score(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14Term(subscription)) {
            problems.add("SUBSCR_14");
        }
        return problems;
    }

    /** SUBSCR_01: feeAmount > 10000. */
    boolean rule1FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_02: attempts > 3. */
    boolean rule2Attempts(Subscription subscription) {
        return subscription.getAttempts() > 3;
    }

    /** SUBSCR_03: priority < 16. */
    boolean rule3Priority(Subscription subscription) {
        return subscription.getPriority() < 16;
    }

    /** SUBSCR_04: limitAmount > 2500. */
    boolean rule4LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SUBSCR_05: score < 34. */
    boolean rule5Score(Subscription subscription) {
        return subscription.getScore() < 34;
    }

    /** SUBSCR_06: term > 29. */
    boolean rule6Term(Subscription subscription) {
        return subscription.getTerm() > 29;
    }

    /** SUBSCR_07: amount < 25000. */
    boolean rule7Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_08: ratePercent < 7.14. */
    boolean rule8RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("7.14")) < 0;
    }

    /** SUBSCR_09: feeAmount > 500. */
    boolean rule9FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_10: attempts < 35. */
    boolean rule10Attempts(Subscription subscription) {
        return subscription.getAttempts() < 35;
    }

    /** SUBSCR_11: priority < 6. */
    boolean rule11Priority(Subscription subscription) {
        return subscription.getPriority() < 6;
    }

    /** SUBSCR_12: limitAmount < 500. */
    boolean rule12LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_13: score < 31. */
    boolean rule13Score(Subscription subscription) {
        return subscription.getScore() < 31;
    }

    /** SUBSCR_14: term < 25. */
    boolean rule14Term(Subscription subscription) {
        return subscription.getTerm() < 25;
    }
}
