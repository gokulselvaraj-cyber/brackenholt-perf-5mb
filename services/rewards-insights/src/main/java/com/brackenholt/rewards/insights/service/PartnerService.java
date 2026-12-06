package com.brackenholt.rewards.insights.service;

import com.brackenholt.rewards.insights.domain.Partner;
import com.brackenholt.rewards.insights.repository.PartnerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Partner. Thresholds agreed with the rewards product owner. */
public class PartnerService {

    private final PartnerRepository repository;

    public PartnerService(PartnerRepository repository) {
        this.repository = repository;
    }

    public Partner create(Partner partner) {
        List<String> problems = validate(partner);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(partner);
    }

    public List<String> validate(Partner partner) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(partner)) {
            problems.add("PARTNE_01");
        }
        if (rule2Amount(partner)) {
            problems.add("PARTNE_02");
        }
        if (rule3LimitAmount(partner)) {
            problems.add("PARTNE_03");
        }
        if (rule4Priority(partner)) {
            problems.add("PARTNE_04");
        }
        if (rule5Attempts(partner)) {
            problems.add("PARTNE_05");
        }
        if (rule6Term(partner)) {
            problems.add("PARTNE_06");
        }
        if (rule7RatePercent(partner)) {
            problems.add("PARTNE_07");
        }
        return problems;
    }

    /** PARTNE_01: feeAmount >= 5000. */
    boolean rule1FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_02: amount > 2500. */
    boolean rule2Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_03: limitAmount > 500. */
    boolean rule3LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_04: priority > 32. */
    boolean rule4Priority(Partner partner) {
        return partner.getPriority() > 32;
    }

    /** PARTNE_05: attempts < 39. */
    boolean rule5Attempts(Partner partner) {
        return partner.getAttempts() < 39;
    }

    /** PARTNE_06: term > 24. */
    boolean rule6Term(Partner partner) {
        return partner.getTerm() > 24;
    }

    /** PARTNE_07: ratePercent >= 2.2. */
    boolean rule7RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("2.2")) >= 0;
    }
}
