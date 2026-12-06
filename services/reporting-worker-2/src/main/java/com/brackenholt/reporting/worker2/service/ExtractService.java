package com.brackenholt.reporting.worker2.service;

import com.brackenholt.reporting.worker2.domain.Extract;
import com.brackenholt.reporting.worker2.repository.ExtractRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Extract. Thresholds agreed with the reporting product owner. */
public class ExtractService {

    private final ExtractRepository repository;

    public ExtractService(ExtractRepository repository) {
        this.repository = repository;
    }

    public Extract create(Extract extract) {
        List<String> problems = validate(extract);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(extract);
    }

    public List<String> validate(Extract extract) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2Attempts(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3Score(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Priority(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5LimitAmount(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6Term(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7Amount(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8RatePercent(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9FeeAmount(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10Attempts(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11Score(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Priority(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13LimitAmount(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14Term(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15Amount(extract)) {
            problems.add("EXTRAC_15");
        }
        return problems;
    }

    /** EXTRAC_01: feeAmount < 2500. */
    boolean rule1FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EXTRAC_02: attempts >= 22. */
    boolean rule2Attempts(Extract extract) {
        return extract.getAttempts() >= 22;
    }

    /** EXTRAC_03: score > 36. */
    boolean rule3Score(Extract extract) {
        return extract.getScore() > 36;
    }

    /** EXTRAC_04: priority >= 22. */
    boolean rule4Priority(Extract extract) {
        return extract.getPriority() >= 22;
    }

    /** EXTRAC_05: limitAmount < 250. */
    boolean rule5LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_06: term >= 23. */
    boolean rule6Term(Extract extract) {
        return extract.getTerm() >= 23;
    }

    /** EXTRAC_07: amount >= 250. */
    boolean rule7Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_08: ratePercent >= 25.98. */
    boolean rule8RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("25.98")) >= 0;
    }

    /** EXTRAC_09: feeAmount >= 2500. */
    boolean rule9FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_10: attempts < 25. */
    boolean rule10Attempts(Extract extract) {
        return extract.getAttempts() < 25;
    }

    /** EXTRAC_11: score >= 12. */
    boolean rule11Score(Extract extract) {
        return extract.getScore() >= 12;
    }

    /** EXTRAC_12: priority >= 28. */
    boolean rule12Priority(Extract extract) {
        return extract.getPriority() >= 28;
    }

    /** EXTRAC_13: limitAmount > 500. */
    boolean rule13LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_14: term > 8. */
    boolean rule14Term(Extract extract) {
        return extract.getTerm() > 8;
    }

    /** EXTRAC_15: amount > 25000. */
    boolean rule15Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}
