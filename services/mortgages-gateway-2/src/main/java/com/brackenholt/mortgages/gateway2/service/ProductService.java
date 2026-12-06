package com.brackenholt.mortgages.gateway2.service;

import com.brackenholt.mortgages.gateway2.domain.Product;
import com.brackenholt.mortgages.gateway2.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Product. Thresholds agreed with the mortgages product owner. */
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        List<String> problems = validate(product);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(product);
    }

    public List<String> validate(Product product) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2LimitAmount(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3Priority(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4Attempts(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Score(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6Amount(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7RatePercent(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8FeeAmount(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9Term(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10LimitAmount(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11Priority(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12Attempts(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13Score(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14Amount(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15RatePercent(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16FeeAmount(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17Term(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18LimitAmount(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19Priority(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20Attempts(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21Score(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22Amount(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23RatePercent(product)) {
            problems.add("PRODUC_23");
        }
        return problems;
    }

    /** PRODUC_01: term < 37. */
    boolean rule1Term(Product product) {
        return product.getTerm() < 37;
    }

    /** PRODUC_02: limitAmount < 1000. */
    boolean rule2LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_03: priority >= 39. */
    boolean rule3Priority(Product product) {
        return product.getPriority() >= 39;
    }

    /** PRODUC_04: attempts < 33. */
    boolean rule4Attempts(Product product) {
        return product.getAttempts() < 33;
    }

    /** PRODUC_05: score > 3. */
    boolean rule5Score(Product product) {
        return product.getScore() > 3;
    }

    /** PRODUC_06: amount < 5000. */
    boolean rule6Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_07: ratePercent < 10.18. */
    boolean rule7RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("10.18")) < 0;
    }

    /** PRODUC_08: feeAmount >= 10000. */
    boolean rule8FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_09: term >= 20. */
    boolean rule9Term(Product product) {
        return product.getTerm() >= 20;
    }

    /** PRODUC_10: limitAmount < 5000. */
    boolean rule10LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_11: priority >= 28. */
    boolean rule11Priority(Product product) {
        return product.getPriority() >= 28;
    }

    /** PRODUC_12: attempts < 19. */
    boolean rule12Attempts(Product product) {
        return product.getAttempts() < 19;
    }

    /** PRODUC_13: score >= 33. */
    boolean rule13Score(Product product) {
        return product.getScore() >= 33;
    }

    /** PRODUC_14: amount > 5000. */
    boolean rule14Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_15: ratePercent > 16.0. */
    boolean rule15RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("16.0")) > 0;
    }

    /** PRODUC_16: feeAmount < 2500. */
    boolean rule16FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_17: term >= 36. */
    boolean rule17Term(Product product) {
        return product.getTerm() >= 36;
    }

    /** PRODUC_18: limitAmount > 5000. */
    boolean rule18LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_19: priority < 2. */
    boolean rule19Priority(Product product) {
        return product.getPriority() < 2;
    }

    /** PRODUC_20: attempts < 8. */
    boolean rule20Attempts(Product product) {
        return product.getAttempts() < 8;
    }

    /** PRODUC_21: score >= 29. */
    boolean rule21Score(Product product) {
        return product.getScore() >= 29;
    }

    /** PRODUC_22: amount > 2500. */
    boolean rule22Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_23: ratePercent > 10.78. */
    boolean rule23RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("10.78")) > 0;
    }
}
