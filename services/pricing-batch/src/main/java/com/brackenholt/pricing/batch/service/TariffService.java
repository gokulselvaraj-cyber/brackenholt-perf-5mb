package com.brackenholt.pricing.batch.service;

import com.brackenholt.pricing.batch.domain.Tariff;
import com.brackenholt.pricing.batch.repository.TariffRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Tariff. Thresholds agreed with the pricing product owner. */
public class TariffService {

    private final TariffRepository repository;

    public TariffService(TariffRepository repository) {
        this.repository = repository;
    }

    public Tariff create(Tariff tariff) {
        List<String> problems = validate(tariff);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(tariff);
    }

    public List<String> validate(Tariff tariff) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(tariff)) {
            problems.add("TARIFF_01");
        }
        if (rule2Amount(tariff)) {
            problems.add("TARIFF_02");
        }
        if (rule3FeeAmount(tariff)) {
            problems.add("TARIFF_03");
        }
        if (rule4RatePercent(tariff)) {
            problems.add("TARIFF_04");
        }
        if (rule5Priority(tariff)) {
            problems.add("TARIFF_05");
        }
        if (rule6Term(tariff)) {
            problems.add("TARIFF_06");
        }
        if (rule7Score(tariff)) {
            problems.add("TARIFF_07");
        }
        return problems;
    }

    /** TARIFF_01: limitAmount < 1000. */
    boolean rule1LimitAmount(Tariff tariff) {
        return tariff.getLimitAmount() != null && tariff.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TARIFF_02: amount > 250. */
    boolean rule2Amount(Tariff tariff) {
        return tariff.getAmount() != null && tariff.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TARIFF_03: feeAmount >= 25000. */
    boolean rule3FeeAmount(Tariff tariff) {
        return tariff.getFeeAmount() != null && tariff.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TARIFF_04: ratePercent >= 17.42. */
    boolean rule4RatePercent(Tariff tariff) {
        return tariff.getRatePercent() != null && tariff.getRatePercent().compareTo(new BigDecimal("17.42")) >= 0;
    }

    /** TARIFF_05: priority > 25. */
    boolean rule5Priority(Tariff tariff) {
        return tariff.getPriority() > 25;
    }

    /** TARIFF_06: term < 22. */
    boolean rule6Term(Tariff tariff) {
        return tariff.getTerm() < 22;
    }

    /** TARIFF_07: score > 6. */
    boolean rule7Score(Tariff tariff) {
        return tariff.getScore() > 6;
    }
}
