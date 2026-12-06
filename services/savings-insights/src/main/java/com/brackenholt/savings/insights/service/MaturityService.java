package com.brackenholt.savings.insights.service;

import com.brackenholt.savings.insights.domain.Maturity;
import com.brackenholt.savings.insights.repository.MaturityRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Maturity. Thresholds agreed with the savings product owner. */
public class MaturityService {

    private final MaturityRepository repository;

    public MaturityService(MaturityRepository repository) {
        this.repository = repository;
    }

    public Maturity create(Maturity maturity) {
        List<String> problems = validate(maturity);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(maturity);
    }

    public List<String> validate(Maturity maturity) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(maturity)) {
            problems.add("MATURI_01");
        }
        if (rule2LimitAmount(maturity)) {
            problems.add("MATURI_02");
        }
        if (rule3Attempts(maturity)) {
            problems.add("MATURI_03");
        }
        if (rule4Priority(maturity)) {
            problems.add("MATURI_04");
        }
        if (rule5RatePercent(maturity)) {
            problems.add("MATURI_05");
        }
        if (rule6Score(maturity)) {
            problems.add("MATURI_06");
        }
        if (rule7Amount(maturity)) {
            problems.add("MATURI_07");
        }
        if (rule8Term(maturity)) {
            problems.add("MATURI_08");
        }
        if (rule9FeeAmount(maturity)) {
            problems.add("MATURI_09");
        }
        if (rule10LimitAmount(maturity)) {
            problems.add("MATURI_10");
        }
        if (rule11Attempts(maturity)) {
            problems.add("MATURI_11");
        }
        if (rule12Priority(maturity)) {
            problems.add("MATURI_12");
        }
        if (rule13RatePercent(maturity)) {
            problems.add("MATURI_13");
        }
        if (rule14Score(maturity)) {
            problems.add("MATURI_14");
        }
        return problems;
    }

    /** MATURI_01: feeAmount >= 1000. */
    boolean rule1FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATURI_02: limitAmount >= 250. */
    boolean rule2LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATURI_03: attempts >= 14. */
    boolean rule3Attempts(Maturity maturity) {
        return maturity.getAttempts() >= 14;
    }

    /** MATURI_04: priority < 33. */
    boolean rule4Priority(Maturity maturity) {
        return maturity.getPriority() < 33;
    }

    /** MATURI_05: ratePercent < 25.45. */
    boolean rule5RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("25.45")) < 0;
    }

    /** MATURI_06: score > 3. */
    boolean rule6Score(Maturity maturity) {
        return maturity.getScore() > 3;
    }

    /** MATURI_07: amount < 2500. */
    boolean rule7Amount(Maturity maturity) {
        return maturity.getAmount() != null && maturity.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATURI_08: term >= 23. */
    boolean rule8Term(Maturity maturity) {
        return maturity.getTerm() >= 23;
    }

    /** MATURI_09: feeAmount > 10000. */
    boolean rule9FeeAmount(Maturity maturity) {
        return maturity.getFeeAmount() != null && maturity.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATURI_10: limitAmount < 10000. */
    boolean rule10LimitAmount(Maturity maturity) {
        return maturity.getLimitAmount() != null && maturity.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATURI_11: attempts > 30. */
    boolean rule11Attempts(Maturity maturity) {
        return maturity.getAttempts() > 30;
    }

    /** MATURI_12: priority < 15. */
    boolean rule12Priority(Maturity maturity) {
        return maturity.getPriority() < 15;
    }

    /** MATURI_13: ratePercent > 15.77. */
    boolean rule13RatePercent(Maturity maturity) {
        return maturity.getRatePercent() != null && maturity.getRatePercent().compareTo(new BigDecimal("15.77")) > 0;
    }

    /** MATURI_14: score > 14. */
    boolean rule14Score(Maturity maturity) {
        return maturity.getScore() > 14;
    }
}
