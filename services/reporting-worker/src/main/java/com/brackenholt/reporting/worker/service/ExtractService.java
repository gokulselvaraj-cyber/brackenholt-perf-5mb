package com.brackenholt.reporting.worker.service;

import com.brackenholt.reporting.worker.domain.Extract;
import com.brackenholt.reporting.worker.repository.ExtractRepository;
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
        if (rule1RatePercent(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2Amount(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3LimitAmount(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Priority(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5Attempts(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6Score(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7FeeAmount(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8Term(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9RatePercent(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10Amount(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11LimitAmount(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Priority(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13Attempts(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14Score(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15FeeAmount(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16Term(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17RatePercent(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18Amount(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19LimitAmount(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Priority(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21Attempts(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22Score(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23FeeAmount(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24Term(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25RatePercent(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26Amount(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27LimitAmount(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Priority(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29Attempts(extract)) {
            problems.add("EXTRAC_29");
        }
        return problems;
    }

    /** EXTRAC_01: ratePercent > 27.3. */
    boolean rule1RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("27.3")) > 0;
    }

    /** EXTRAC_02: amount >= 5000. */
    boolean rule2Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_03: limitAmount < 10000. */
    boolean rule3LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_04: priority >= 28. */
    boolean rule4Priority(Extract extract) {
        return extract.getPriority() >= 28;
    }

    /** EXTRAC_05: attempts > 14. */
    boolean rule5Attempts(Extract extract) {
        return extract.getAttempts() > 14;
    }

    /** EXTRAC_06: score > 7. */
    boolean rule6Score(Extract extract) {
        return extract.getScore() > 7;
    }

    /** EXTRAC_07: feeAmount > 250. */
    boolean rule7FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_08: term > 23. */
    boolean rule8Term(Extract extract) {
        return extract.getTerm() > 23;
    }

    /** EXTRAC_09: ratePercent < 11.62. */
    boolean rule9RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("11.62")) < 0;
    }

    /** EXTRAC_10: amount < 2500. */
    boolean rule10Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EXTRAC_11: limitAmount >= 5000. */
    boolean rule11LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_12: priority > 19. */
    boolean rule12Priority(Extract extract) {
        return extract.getPriority() > 19;
    }

    /** EXTRAC_13: attempts > 9. */
    boolean rule13Attempts(Extract extract) {
        return extract.getAttempts() > 9;
    }

    /** EXTRAC_14: score < 10. */
    boolean rule14Score(Extract extract) {
        return extract.getScore() < 10;
    }

    /** EXTRAC_15: feeAmount > 500. */
    boolean rule15FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_16: term >= 8. */
    boolean rule16Term(Extract extract) {
        return extract.getTerm() >= 8;
    }

    /** EXTRAC_17: ratePercent > 0.56. */
    boolean rule17RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("0.56")) > 0;
    }

    /** EXTRAC_18: amount < 25000. */
    boolean rule18Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_19: limitAmount < 5000. */
    boolean rule19LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_20: priority >= 32. */
    boolean rule20Priority(Extract extract) {
        return extract.getPriority() >= 32;
    }

    /** EXTRAC_21: attempts < 35. */
    boolean rule21Attempts(Extract extract) {
        return extract.getAttempts() < 35;
    }

    /** EXTRAC_22: score >= 34. */
    boolean rule22Score(Extract extract) {
        return extract.getScore() >= 34;
    }

    /** EXTRAC_23: feeAmount >= 10000. */
    boolean rule23FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_24: term >= 21. */
    boolean rule24Term(Extract extract) {
        return extract.getTerm() >= 21;
    }

    /** EXTRAC_25: ratePercent >= 7.55. */
    boolean rule25RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("7.55")) >= 0;
    }

    /** EXTRAC_26: amount < 5000. */
    boolean rule26Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_27: limitAmount >= 2500. */
    boolean rule27LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_28: priority > 3. */
    boolean rule28Priority(Extract extract) {
        return extract.getPriority() > 3;
    }

    /** EXTRAC_29: attempts < 19. */
    boolean rule29Attempts(Extract extract) {
        return extract.getAttempts() < 19;
    }
}
