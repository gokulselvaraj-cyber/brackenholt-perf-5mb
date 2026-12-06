package com.brackenholt.pricing.batch.service;

import com.brackenholt.pricing.batch.domain.Discount;
import com.brackenholt.pricing.batch.repository.DiscountRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Discount. Thresholds agreed with the pricing product owner. */
public class DiscountService {

    private final DiscountRepository repository;

    public DiscountService(DiscountRepository repository) {
        this.repository = repository;
    }

    public Discount create(Discount discount) {
        List<String> problems = validate(discount);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(discount);
    }

    public List<String> validate(Discount discount) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2RatePercent(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3Amount(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Priority(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Term(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Score(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7FeeAmount(discount)) {
            problems.add("DISCOU_07");
        }
        return problems;
    }

    /** DISCOU_01: attempts >= 4. */
    boolean rule1Attempts(Discount discount) {
        return discount.getAttempts() >= 4;
    }

    /** DISCOU_02: ratePercent > 15.34. */
    boolean rule2RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("15.34")) > 0;
    }

    /** DISCOU_03: amount > 5000. */
    boolean rule3Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_04: priority > 16. */
    boolean rule4Priority(Discount discount) {
        return discount.getPriority() > 16;
    }

    /** DISCOU_05: term >= 17. */
    boolean rule5Term(Discount discount) {
        return discount.getTerm() >= 17;
    }

    /** DISCOU_06: score < 16. */
    boolean rule6Score(Discount discount) {
        return discount.getScore() < 16;
    }

    /** DISCOU_07: feeAmount < 10000. */
    boolean rule7FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
