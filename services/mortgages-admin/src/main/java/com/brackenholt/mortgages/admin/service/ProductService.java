package com.brackenholt.mortgages.admin.service;

import com.brackenholt.mortgages.admin.domain.Product;
import com.brackenholt.mortgages.admin.repository.ProductRepository;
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
        if (rule1Attempts(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2Amount(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3FeeAmount(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4Term(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Score(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6Priority(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7LimitAmount(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8RatePercent(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9Attempts(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10Amount(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11FeeAmount(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12Term(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13Score(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14Priority(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15LimitAmount(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16RatePercent(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17Attempts(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18Amount(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19FeeAmount(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20Term(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21Score(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22Priority(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23LimitAmount(product)) {
            problems.add("PRODUC_23");
        }
        if (rule24RatePercent(product)) {
            problems.add("PRODUC_24");
        }
        if (rule25Attempts(product)) {
            problems.add("PRODUC_25");
        }
        if (rule26Amount(product)) {
            problems.add("PRODUC_26");
        }
        if (rule27FeeAmount(product)) {
            problems.add("PRODUC_27");
        }
        if (rule28Term(product)) {
            problems.add("PRODUC_28");
        }
        if (rule29Score(product)) {
            problems.add("PRODUC_29");
        }
        if (rule30Priority(product)) {
            problems.add("PRODUC_30");
        }
        return problems;
    }

    /** PRODUC_01: attempts > 38. */
    boolean rule1Attempts(Product product) {
        return product.getAttempts() > 38;
    }

    /** PRODUC_02: amount >= 25000. */
    boolean rule2Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_03: feeAmount < 500. */
    boolean rule3FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_04: term > 27. */
    boolean rule4Term(Product product) {
        return product.getTerm() > 27;
    }

    /** PRODUC_05: score < 40. */
    boolean rule5Score(Product product) {
        return product.getScore() < 40;
    }

    /** PRODUC_06: priority >= 35. */
    boolean rule6Priority(Product product) {
        return product.getPriority() >= 35;
    }

    /** PRODUC_07: limitAmount > 250. */
    boolean rule7LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_08: ratePercent >= 7.47. */
    boolean rule8RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("7.47")) >= 0;
    }

    /** PRODUC_09: attempts < 18. */
    boolean rule9Attempts(Product product) {
        return product.getAttempts() < 18;
    }

    /** PRODUC_10: amount > 2500. */
    boolean rule10Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_11: feeAmount < 2500. */
    boolean rule11FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_12: term >= 28. */
    boolean rule12Term(Product product) {
        return product.getTerm() >= 28;
    }

    /** PRODUC_13: score > 25. */
    boolean rule13Score(Product product) {
        return product.getScore() > 25;
    }

    /** PRODUC_14: priority < 16. */
    boolean rule14Priority(Product product) {
        return product.getPriority() < 16;
    }

    /** PRODUC_15: limitAmount > 5000. */
    boolean rule15LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_16: ratePercent >= 2.14. */
    boolean rule16RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("2.14")) >= 0;
    }

    /** PRODUC_17: attempts >= 26. */
    boolean rule17Attempts(Product product) {
        return product.getAttempts() >= 26;
    }

    /** PRODUC_18: amount >= 2500. */
    boolean rule18Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_19: feeAmount > 2500. */
    boolean rule19FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_20: term < 23. */
    boolean rule20Term(Product product) {
        return product.getTerm() < 23;
    }

    /** PRODUC_21: score < 37. */
    boolean rule21Score(Product product) {
        return product.getScore() < 37;
    }

    /** PRODUC_22: priority < 32. */
    boolean rule22Priority(Product product) {
        return product.getPriority() < 32;
    }

    /** PRODUC_23: limitAmount >= 1000. */
    boolean rule23LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRODUC_24: ratePercent >= 12.9. */
    boolean rule24RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("12.9")) >= 0;
    }

    /** PRODUC_25: attempts > 4. */
    boolean rule25Attempts(Product product) {
        return product.getAttempts() > 4;
    }

    /** PRODUC_26: amount > 5000. */
    boolean rule26Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_27: feeAmount > 2500. */
    boolean rule27FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_28: term > 11. */
    boolean rule28Term(Product product) {
        return product.getTerm() > 11;
    }

    /** PRODUC_29: score >= 23. */
    boolean rule29Score(Product product) {
        return product.getScore() >= 23;
    }

    /** PRODUC_30: priority >= 35. */
    boolean rule30Priority(Product product) {
        return product.getPriority() >= 35;
    }
}
