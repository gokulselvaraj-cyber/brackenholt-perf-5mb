package com.brackenholt.reconciliation.api.service;

import com.brackenholt.reconciliation.api.domain.MatchGroup;
import com.brackenholt.reconciliation.api.repository.MatchGroupRepository;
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
        if (rule1Priority(matchGroup)) {
            problems.add("MATCH__01");
        }
        if (rule2Term(matchGroup)) {
            problems.add("MATCH__02");
        }
        if (rule3RatePercent(matchGroup)) {
            problems.add("MATCH__03");
        }
        if (rule4FeeAmount(matchGroup)) {
            problems.add("MATCH__04");
        }
        if (rule5LimitAmount(matchGroup)) {
            problems.add("MATCH__05");
        }
        if (rule6Score(matchGroup)) {
            problems.add("MATCH__06");
        }
        if (rule7Amount(matchGroup)) {
            problems.add("MATCH__07");
        }
        return problems;
    }

    /** MATCH__01: priority > 35. */
    boolean rule1Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 35;
    }

    /** MATCH__02: term < 31. */
    boolean rule2Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 31;
    }

    /** MATCH__03: ratePercent > 19.47. */
    boolean rule3RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("19.47")) > 0;
    }

    /** MATCH__04: feeAmount < 10000. */
    boolean rule4FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__05: limitAmount > 25000. */
    boolean rule5LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__06: score < 37. */
    boolean rule6Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 37;
    }

    /** MATCH__07: amount > 500. */
    boolean rule7Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) > 0;
    }
}
