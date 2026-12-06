package com.brackenholt.rewards.admin.service;

import com.brackenholt.rewards.admin.domain.Partner;
import com.brackenholt.rewards.admin.repository.PartnerRepository;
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
        if (rule1Term(partner)) {
            problems.add("PARTNE_01");
        }
        if (rule2RatePercent(partner)) {
            problems.add("PARTNE_02");
        }
        if (rule3Amount(partner)) {
            problems.add("PARTNE_03");
        }
        if (rule4Attempts(partner)) {
            problems.add("PARTNE_04");
        }
        if (rule5Priority(partner)) {
            problems.add("PARTNE_05");
        }
        if (rule6Score(partner)) {
            problems.add("PARTNE_06");
        }
        if (rule7FeeAmount(partner)) {
            problems.add("PARTNE_07");
        }
        if (rule8LimitAmount(partner)) {
            problems.add("PARTNE_08");
        }
        if (rule9Term(partner)) {
            problems.add("PARTNE_09");
        }
        if (rule10RatePercent(partner)) {
            problems.add("PARTNE_10");
        }
        if (rule11Amount(partner)) {
            problems.add("PARTNE_11");
        }
        if (rule12Attempts(partner)) {
            problems.add("PARTNE_12");
        }
        if (rule13Priority(partner)) {
            problems.add("PARTNE_13");
        }
        if (rule14Score(partner)) {
            problems.add("PARTNE_14");
        }
        return problems;
    }

    /** PARTNE_01: term >= 23. */
    boolean rule1Term(Partner partner) {
        return partner.getTerm() >= 23;
    }

    /** PARTNE_02: ratePercent >= 10.39. */
    boolean rule2RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("10.39")) >= 0;
    }

    /** PARTNE_03: amount >= 1000. */
    boolean rule3Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PARTNE_04: attempts >= 34. */
    boolean rule4Attempts(Partner partner) {
        return partner.getAttempts() >= 34;
    }

    /** PARTNE_05: priority < 38. */
    boolean rule5Priority(Partner partner) {
        return partner.getPriority() < 38;
    }

    /** PARTNE_06: score >= 6. */
    boolean rule6Score(Partner partner) {
        return partner.getScore() >= 6;
    }

    /** PARTNE_07: feeAmount >= 500. */
    boolean rule7FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PARTNE_08: limitAmount > 10000. */
    boolean rule8LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PARTNE_09: term > 38. */
    boolean rule9Term(Partner partner) {
        return partner.getTerm() > 38;
    }

    /** PARTNE_10: ratePercent > 12.68. */
    boolean rule10RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("12.68")) > 0;
    }

    /** PARTNE_11: amount > 5000. */
    boolean rule11Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_12: attempts >= 37. */
    boolean rule12Attempts(Partner partner) {
        return partner.getAttempts() >= 37;
    }

    /** PARTNE_13: priority >= 21. */
    boolean rule13Priority(Partner partner) {
        return partner.getPriority() >= 21;
    }

    /** PARTNE_14: score > 36. */
    boolean rule14Score(Partner partner) {
        return partner.getScore() > 36;
    }
}
