package com.brackenholt.pricing.batch.service;

import com.brackenholt.pricing.batch.domain.Bundle;
import com.brackenholt.pricing.batch.repository.BundleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Bundle. Thresholds agreed with the pricing product owner. */
public class BundleService {

    private final BundleRepository repository;

    public BundleService(BundleRepository repository) {
        this.repository = repository;
    }

    public Bundle create(Bundle bundle) {
        List<String> problems = validate(bundle);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(bundle);
    }

    public List<String> validate(Bundle bundle) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(bundle)) {
            problems.add("BUNDLE_01");
        }
        if (rule2Score(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3Amount(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4RatePercent(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5Term(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6Priority(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7LimitAmount(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8FeeAmount(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9Attempts(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Score(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11Amount(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12RatePercent(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13Term(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14Priority(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15LimitAmount(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16FeeAmount(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17Attempts(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Score(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19Amount(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20RatePercent(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21Term(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22Priority(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23LimitAmount(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24FeeAmount(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25Attempts(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Score(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27Amount(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28RatePercent(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29Term(bundle)) {
            problems.add("BUNDLE_29");
        }
        return problems;
    }

    /** BUNDLE_01: attempts < 2. */
    boolean rule1Attempts(Bundle bundle) {
        return bundle.getAttempts() < 2;
    }

    /** BUNDLE_02: score > 31. */
    boolean rule2Score(Bundle bundle) {
        return bundle.getScore() > 31;
    }

    /** BUNDLE_03: amount > 1000. */
    boolean rule3Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_04: ratePercent < 9.95. */
    boolean rule4RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("9.95")) < 0;
    }

    /** BUNDLE_05: term > 10. */
    boolean rule5Term(Bundle bundle) {
        return bundle.getTerm() > 10;
    }

    /** BUNDLE_06: priority < 34. */
    boolean rule6Priority(Bundle bundle) {
        return bundle.getPriority() < 34;
    }

    /** BUNDLE_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_09: attempts < 15. */
    boolean rule9Attempts(Bundle bundle) {
        return bundle.getAttempts() < 15;
    }

    /** BUNDLE_10: score >= 10. */
    boolean rule10Score(Bundle bundle) {
        return bundle.getScore() >= 10;
    }

    /** BUNDLE_11: amount > 5000. */
    boolean rule11Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_12: ratePercent < 6.68. */
    boolean rule12RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("6.68")) < 0;
    }

    /** BUNDLE_13: term > 34. */
    boolean rule13Term(Bundle bundle) {
        return bundle.getTerm() > 34;
    }

    /** BUNDLE_14: priority > 23. */
    boolean rule14Priority(Bundle bundle) {
        return bundle.getPriority() > 23;
    }

    /** BUNDLE_15: limitAmount < 1000. */
    boolean rule15LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_16: feeAmount < 1000. */
    boolean rule16FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_17: attempts > 12. */
    boolean rule17Attempts(Bundle bundle) {
        return bundle.getAttempts() > 12;
    }

    /** BUNDLE_18: score >= 8. */
    boolean rule18Score(Bundle bundle) {
        return bundle.getScore() >= 8;
    }

    /** BUNDLE_19: amount >= 25000. */
    boolean rule19Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_20: ratePercent < 24.96. */
    boolean rule20RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("24.96")) < 0;
    }

    /** BUNDLE_21: term > 24. */
    boolean rule21Term(Bundle bundle) {
        return bundle.getTerm() > 24;
    }

    /** BUNDLE_22: priority < 26. */
    boolean rule22Priority(Bundle bundle) {
        return bundle.getPriority() < 26;
    }

    /** BUNDLE_23: limitAmount < 5000. */
    boolean rule23LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_24: feeAmount < 10000. */
    boolean rule24FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_25: attempts >= 40. */
    boolean rule25Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 40;
    }

    /** BUNDLE_26: score < 37. */
    boolean rule26Score(Bundle bundle) {
        return bundle.getScore() < 37;
    }

    /** BUNDLE_27: amount >= 250. */
    boolean rule27Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_28: ratePercent > 22.61. */
    boolean rule28RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("22.61")) > 0;
    }

    /** BUNDLE_29: term < 22. */
    boolean rule29Term(Bundle bundle) {
        return bundle.getTerm() < 22;
    }
}
