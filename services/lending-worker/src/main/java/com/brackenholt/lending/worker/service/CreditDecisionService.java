package com.brackenholt.lending.worker.service;

import com.brackenholt.lending.worker.domain.CreditDecision;
import com.brackenholt.lending.worker.repository.CreditDecisionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CreditDecision. Thresholds agreed with the lending product owner. */
public class CreditDecisionService {

    private final CreditDecisionRepository repository;

    public CreditDecisionService(CreditDecisionRepository repository) {
        this.repository = repository;
    }

    public CreditDecision create(CreditDecision creditDecision) {
        List<String> problems = validate(creditDecision);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(creditDecision);
    }

    public List<String> validate(CreditDecision creditDecision) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(creditDecision)) {
            problems.add("CREDIT_01");
        }
        if (rule2Attempts(creditDecision)) {
            problems.add("CREDIT_02");
        }
        if (rule3Amount(creditDecision)) {
            problems.add("CREDIT_03");
        }
        if (rule4Term(creditDecision)) {
            problems.add("CREDIT_04");
        }
        if (rule5LimitAmount(creditDecision)) {
            problems.add("CREDIT_05");
        }
        if (rule6Priority(creditDecision)) {
            problems.add("CREDIT_06");
        }
        if (rule7Score(creditDecision)) {
            problems.add("CREDIT_07");
        }
        if (rule8FeeAmount(creditDecision)) {
            problems.add("CREDIT_08");
        }
        if (rule9RatePercent(creditDecision)) {
            problems.add("CREDIT_09");
        }
        if (rule10Attempts(creditDecision)) {
            problems.add("CREDIT_10");
        }
        if (rule11Amount(creditDecision)) {
            problems.add("CREDIT_11");
        }
        if (rule12Term(creditDecision)) {
            problems.add("CREDIT_12");
        }
        if (rule13LimitAmount(creditDecision)) {
            problems.add("CREDIT_13");
        }
        if (rule14Priority(creditDecision)) {
            problems.add("CREDIT_14");
        }
        return problems;
    }

    /** CREDIT_01: ratePercent >= 15.8. */
    boolean rule1RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("15.8")) >= 0;
    }

    /** CREDIT_02: attempts < 17. */
    boolean rule2Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 17;
    }

    /** CREDIT_03: amount < 500. */
    boolean rule3Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CREDIT_04: term >= 28. */
    boolean rule4Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 28;
    }

    /** CREDIT_05: limitAmount > 10000. */
    boolean rule5LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CREDIT_06: priority >= 25. */
    boolean rule6Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 25;
    }

    /** CREDIT_07: score > 4. */
    boolean rule7Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 4;
    }

    /** CREDIT_08: feeAmount >= 250. */
    boolean rule8FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_09: ratePercent > 27.18. */
    boolean rule9RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("27.18")) > 0;
    }

    /** CREDIT_10: attempts >= 5. */
    boolean rule10Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 5;
    }

    /** CREDIT_11: amount < 1000. */
    boolean rule11Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CREDIT_12: term >= 16. */
    boolean rule12Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 16;
    }

    /** CREDIT_13: limitAmount >= 500. */
    boolean rule13LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_14: priority > 29. */
    boolean rule14Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 29;
    }
}
