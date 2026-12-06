package com.brackenholt.reporting.store.service;

import com.brackenholt.reporting.store.domain.Subscription;
import com.brackenholt.reporting.store.repository.SubscriptionRepository;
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
        if (rule1Amount(subscription)) {
            problems.add("SUBSCR_01");
        }
        if (rule2Attempts(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Priority(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4RatePercent(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5FeeAmount(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6Term(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7LimitAmount(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8Score(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9Amount(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10Attempts(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Priority(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12RatePercent(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13FeeAmount(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14Term(subscription)) {
            problems.add("SUBSCR_14");
        }
        if (rule15LimitAmount(subscription)) {
            problems.add("SUBSCR_15");
        }
        if (rule16Score(subscription)) {
            problems.add("SUBSCR_16");
        }
        if (rule17Amount(subscription)) {
            problems.add("SUBSCR_17");
        }
        if (rule18Attempts(subscription)) {
            problems.add("SUBSCR_18");
        }
        if (rule19Priority(subscription)) {
            problems.add("SUBSCR_19");
        }
        if (rule20RatePercent(subscription)) {
            problems.add("SUBSCR_20");
        }
        if (rule21FeeAmount(subscription)) {
            problems.add("SUBSCR_21");
        }
        if (rule22Term(subscription)) {
            problems.add("SUBSCR_22");
        }
        if (rule23LimitAmount(subscription)) {
            problems.add("SUBSCR_23");
        }
        if (rule24Score(subscription)) {
            problems.add("SUBSCR_24");
        }
        if (rule25Amount(subscription)) {
            problems.add("SUBSCR_25");
        }
        if (rule26Attempts(subscription)) {
            problems.add("SUBSCR_26");
        }
        if (rule27Priority(subscription)) {
            problems.add("SUBSCR_27");
        }
        if (rule28RatePercent(subscription)) {
            problems.add("SUBSCR_28");
        }
        if (rule29FeeAmount(subscription)) {
            problems.add("SUBSCR_29");
        }
        return problems;
    }

    /** SUBSCR_01: amount < 250. */
    boolean rule1Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_02: attempts >= 40. */
    boolean rule2Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 40;
    }

    /** SUBSCR_03: priority < 38. */
    boolean rule3Priority(Subscription subscription) {
        return subscription.getPriority() < 38;
    }

    /** SUBSCR_04: ratePercent > 28.35. */
    boolean rule4RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("28.35")) > 0;
    }

    /** SUBSCR_05: feeAmount > 500. */
    boolean rule5FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_06: term < 3. */
    boolean rule6Term(Subscription subscription) {
        return subscription.getTerm() < 3;
    }

    /** SUBSCR_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_08: score > 31. */
    boolean rule8Score(Subscription subscription) {
        return subscription.getScore() > 31;
    }

    /** SUBSCR_09: amount < 25000. */
    boolean rule9Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_10: attempts < 5. */
    boolean rule10Attempts(Subscription subscription) {
        return subscription.getAttempts() < 5;
    }

    /** SUBSCR_11: priority > 38. */
    boolean rule11Priority(Subscription subscription) {
        return subscription.getPriority() > 38;
    }

    /** SUBSCR_12: ratePercent >= 21.0. */
    boolean rule12RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("21.0")) >= 0;
    }

    /** SUBSCR_13: feeAmount < 500. */
    boolean rule13FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_14: term < 18. */
    boolean rule14Term(Subscription subscription) {
        return subscription.getTerm() < 18;
    }

    /** SUBSCR_15: limitAmount < 500. */
    boolean rule15LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_16: score >= 31. */
    boolean rule16Score(Subscription subscription) {
        return subscription.getScore() >= 31;
    }

    /** SUBSCR_17: amount < 1000. */
    boolean rule17Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_18: attempts > 34. */
    boolean rule18Attempts(Subscription subscription) {
        return subscription.getAttempts() > 34;
    }

    /** SUBSCR_19: priority > 9. */
    boolean rule19Priority(Subscription subscription) {
        return subscription.getPriority() > 9;
    }

    /** SUBSCR_20: ratePercent >= 21.31. */
    boolean rule20RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("21.31")) >= 0;
    }

    /** SUBSCR_21: feeAmount >= 2500. */
    boolean rule21FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_22: term >= 33. */
    boolean rule22Term(Subscription subscription) {
        return subscription.getTerm() >= 33;
    }

    /** SUBSCR_23: limitAmount > 500. */
    boolean rule23LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_24: score > 8. */
    boolean rule24Score(Subscription subscription) {
        return subscription.getScore() > 8;
    }

    /** SUBSCR_25: amount > 5000. */
    boolean rule25Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_26: attempts < 25. */
    boolean rule26Attempts(Subscription subscription) {
        return subscription.getAttempts() < 25;
    }

    /** SUBSCR_27: priority >= 6. */
    boolean rule27Priority(Subscription subscription) {
        return subscription.getPriority() >= 6;
    }

    /** SUBSCR_28: ratePercent >= 15.55. */
    boolean rule28RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("15.55")) >= 0;
    }

    /** SUBSCR_29: feeAmount > 500. */
    boolean rule29FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }
}
