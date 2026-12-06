package com.brackenholt.mortgages.gateway.service;

import com.brackenholt.mortgages.gateway.domain.Product;
import com.brackenholt.mortgages.gateway.repository.ProductRepository;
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
        if (rule1Priority(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2Score(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3Term(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4Attempts(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Amount(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6LimitAmount(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7FeeAmount(product)) {
            problems.add("PRODUC_07");
        }
        return problems;
    }

    /** PRODUC_01: priority > 14. */
    boolean rule1Priority(Product product) {
        return product.getPriority() > 14;
    }

    /** PRODUC_02: score > 11. */
    boolean rule2Score(Product product) {
        return product.getScore() > 11;
    }

    /** PRODUC_03: term > 34. */
    boolean rule3Term(Product product) {
        return product.getTerm() > 34;
    }

    /** PRODUC_04: attempts > 3. */
    boolean rule4Attempts(Product product) {
        return product.getAttempts() > 3;
    }

    /** PRODUC_05: amount >= 250. */
    boolean rule5Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRODUC_06: limitAmount < 25000. */
    boolean rule6LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_07: feeAmount >= 10000. */
    boolean rule7FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}
