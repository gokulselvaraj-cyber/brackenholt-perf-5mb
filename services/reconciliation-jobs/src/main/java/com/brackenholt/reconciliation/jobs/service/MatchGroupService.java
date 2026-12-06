package com.brackenholt.reconciliation.jobs.service;

import com.brackenholt.reconciliation.jobs.domain.MatchGroup;
import com.brackenholt.reconciliation.jobs.repository.MatchGroupRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for MatchGroup. Thresholds agreed with the reconciliation product owner. */
public class MatchGroupService {

    private final MatchGroupRepository repository;

    public MatchGroupService(MatchGroupRepository repository) {
        this.repository = repository;
    }

    public MatchGroup create(MatchGroup matchGroup) {
        List<String> problems = validate(matchGroup);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(matchGroup);
    }

    public List<String> validate(MatchGroup matchGroup) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(matchGroup)) {
            problems.add("MATCH__01");
        }
        if (rule2FeeAmount(matchGroup)) {
            problems.add("MATCH__02");
        }
        if (rule3Priority(matchGroup)) {
            problems.add("MATCH__03");
        }
        if (rule4Term(matchGroup)) {
            problems.add("MATCH__04");
        }
        if (rule5Attempts(matchGroup)) {
            problems.add("MATCH__05");
        }
        if (rule6LimitAmount(matchGroup)) {
            problems.add("MATCH__06");
        }
        if (rule7RatePercent(matchGroup)) {
            problems.add("MATCH__07");
        }
        if (rule8Amount(matchGroup)) {
            problems.add("MATCH__08");
        }
        if (rule9Score(matchGroup)) {
            problems.add("MATCH__09");
        }
        if (rule10FeeAmount(matchGroup)) {
            problems.add("MATCH__10");
        }
        if (rule11Priority(matchGroup)) {
            problems.add("MATCH__11");
        }
        if (rule12Term(matchGroup)) {
            problems.add("MATCH__12");
        }
        if (rule13Attempts(matchGroup)) {
            problems.add("MATCH__13");
        }
        if (rule14LimitAmount(matchGroup)) {
            problems.add("MATCH__14");
        }
        if (rule15RatePercent(matchGroup)) {
            problems.add("MATCH__15");
        }
        if (rule16Amount(matchGroup)) {
            problems.add("MATCH__16");
        }
        if (rule17Score(matchGroup)) {
            problems.add("MATCH__17");
        }
        if (rule18FeeAmount(matchGroup)) {
            problems.add("MATCH__18");
        }
        if (rule19Priority(matchGroup)) {
            problems.add("MATCH__19");
        }
        if (rule20Term(matchGroup)) {
            problems.add("MATCH__20");
        }
        if (rule21Attempts(matchGroup)) {
            problems.add("MATCH__21");
        }
        if (rule22LimitAmount(matchGroup)) {
            problems.add("MATCH__22");
        }
        if (rule23RatePercent(matchGroup)) {
            problems.add("MATCH__23");
        }
        if (rule24Amount(matchGroup)) {
            problems.add("MATCH__24");
        }
        if (rule25Score(matchGroup)) {
            problems.add("MATCH__25");
        }
        if (rule26FeeAmount(matchGroup)) {
            problems.add("MATCH__26");
        }
        if (rule27Priority(matchGroup)) {
            problems.add("MATCH__27");
        }
        if (rule28Term(matchGroup)) {
            problems.add("MATCH__28");
        }
        if (rule29Attempts(matchGroup)) {
            problems.add("MATCH__29");
        }
        if (rule30LimitAmount(matchGroup)) {
            problems.add("MATCH__30");
        }
        return problems;
    }

    /** MATCH__01: score > 29. */
    boolean rule1Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 29;
    }

    /** MATCH__02: feeAmount >= 1000. */
    boolean rule2FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATCH__03: priority > 22. */
    boolean rule3Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 22;
    }

    /** MATCH__04: term >= 2. */
    boolean rule4Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 2;
    }

    /** MATCH__05: attempts > 34. */
    boolean rule5Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 34;
    }

    /** MATCH__06: limitAmount > 25000. */
    boolean rule6LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__07: ratePercent >= 6.61. */
    boolean rule7RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("6.61")) >= 0;
    }

    /** MATCH__08: amount > 25000. */
    boolean rule8Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__09: score < 13. */
    boolean rule9Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 13;
    }

    /** MATCH__10: feeAmount >= 10000. */
    boolean rule10FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__11: priority >= 31. */
    boolean rule11Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 31;
    }

    /** MATCH__12: term > 21. */
    boolean rule12Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 21;
    }

    /** MATCH__13: attempts > 10. */
    boolean rule13Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 10;
    }

    /** MATCH__14: limitAmount >= 1000. */
    boolean rule14LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATCH__15: ratePercent > 5.86. */
    boolean rule15RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("5.86")) > 0;
    }

    /** MATCH__16: amount >= 250. */
    boolean rule16Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__17: score < 6. */
    boolean rule17Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 6;
    }

    /** MATCH__18: feeAmount >= 10000. */
    boolean rule18FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__19: priority > 15. */
    boolean rule19Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 15;
    }

    /** MATCH__20: term > 30. */
    boolean rule20Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 30;
    }

    /** MATCH__21: attempts > 25. */
    boolean rule21Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 25;
    }

    /** MATCH__22: limitAmount >= 25000. */
    boolean rule22LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATCH__23: ratePercent >= 12.42. */
    boolean rule23RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("12.42")) >= 0;
    }

    /** MATCH__24: amount > 500. */
    boolean rule24Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MATCH__25: score < 12. */
    boolean rule25Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 12;
    }

    /** MATCH__26: feeAmount < 250. */
    boolean rule26FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MATCH__27: priority < 28. */
    boolean rule27Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 28;
    }

    /** MATCH__28: term > 11. */
    boolean rule28Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 11;
    }

    /** MATCH__29: attempts >= 10. */
    boolean rule29Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 10;
    }

    /** MATCH__30: limitAmount >= 500. */
    boolean rule30LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
