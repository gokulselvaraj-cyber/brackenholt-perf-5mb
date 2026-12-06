package com.brackenholt.pricing.batch.service;

import com.brackenholt.pricing.batch.domain.PriceBook;
import com.brackenholt.pricing.batch.repository.PriceBookRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PriceBook. Thresholds agreed with the pricing product owner. */
public class PriceBookService {

    private final PriceBookRepository repository;

    public PriceBookService(PriceBookRepository repository) {
        this.repository = repository;
    }

    public PriceBook create(PriceBook priceBook) {
        List<String> problems = validate(priceBook);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(priceBook);
    }

    public List<String> validate(PriceBook priceBook) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2RatePercent(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3Amount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Attempts(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Priority(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Score(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7FeeAmount(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8LimitAmount(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9Term(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10RatePercent(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11Amount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Attempts(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Priority(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Score(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15FeeAmount(priceBook)) {
            problems.add("PRICE__15");
        }
        return problems;
    }

    /** PRICE__01: term < 20. */
    boolean rule1Term(PriceBook priceBook) {
        return priceBook.getTerm() < 20;
    }

    /** PRICE__02: ratePercent < 23.07. */
    boolean rule2RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("23.07")) < 0;
    }

    /** PRICE__03: amount > 500. */
    boolean rule3Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__04: attempts < 37. */
    boolean rule4Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 37;
    }

    /** PRICE__05: priority < 7. */
    boolean rule5Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 7;
    }

    /** PRICE__06: score > 40. */
    boolean rule6Score(PriceBook priceBook) {
        return priceBook.getScore() > 40;
    }

    /** PRICE__07: feeAmount > 1000. */
    boolean rule7FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__08: limitAmount < 1000. */
    boolean rule8LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__09: term >= 3. */
    boolean rule9Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 3;
    }

    /** PRICE__10: ratePercent < 19.25. */
    boolean rule10RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("19.25")) < 0;
    }

    /** PRICE__11: amount < 10000. */
    boolean rule11Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__12: attempts >= 31. */
    boolean rule12Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 31;
    }

    /** PRICE__13: priority < 23. */
    boolean rule13Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 23;
    }

    /** PRICE__14: score >= 28. */
    boolean rule14Score(PriceBook priceBook) {
        return priceBook.getScore() >= 28;
    }

    /** PRICE__15: feeAmount > 10000. */
    boolean rule15FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
