package com.brackenholt.cards.gateway.service;

import com.brackenholt.cards.gateway.domain.Settlement;
import com.brackenholt.cards.gateway.repository.SettlementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Settlement. Thresholds agreed with the cards product owner. */
public class SettlementService {

    private final SettlementRepository repository;

    public SettlementService(SettlementRepository repository) {
        this.repository = repository;
    }

    public Settlement create(Settlement settlement) {
        List<String> problems = validate(settlement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(settlement);
    }

    public List<String> validate(Settlement settlement) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(settlement)) {
            problems.add("SETTLE_01");
        }
        if (rule2Priority(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3RatePercent(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4Amount(settlement)) {
            problems.add("SETTLE_04");
        }
        if (rule5Term(settlement)) {
            problems.add("SETTLE_05");
        }
        if (rule6Score(settlement)) {
            problems.add("SETTLE_06");
        }
        if (rule7FeeAmount(settlement)) {
            problems.add("SETTLE_07");
        }
        if (rule8Attempts(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9LimitAmount(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10Priority(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11RatePercent(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12Amount(settlement)) {
            problems.add("SETTLE_12");
        }
        if (rule13Term(settlement)) {
            problems.add("SETTLE_13");
        }
        if (rule14Score(settlement)) {
            problems.add("SETTLE_14");
        }
        if (rule15FeeAmount(settlement)) {
            problems.add("SETTLE_15");
        }
        if (rule16Attempts(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17LimitAmount(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18Priority(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19RatePercent(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20Amount(settlement)) {
            problems.add("SETTLE_20");
        }
        if (rule21Term(settlement)) {
            problems.add("SETTLE_21");
        }
        if (rule22Score(settlement)) {
            problems.add("SETTLE_22");
        }
        return problems;
    }

    /** SETTLE_01: limitAmount >= 10000. */
    boolean rule1LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_02: priority >= 40. */
    boolean rule2Priority(Settlement settlement) {
        return settlement.getPriority() >= 40;
    }

    /** SETTLE_03: ratePercent > 3.25. */
    boolean rule3RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("3.25")) > 0;
    }

    /** SETTLE_04: amount > 5000. */
    boolean rule4Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_05: term < 35. */
    boolean rule5Term(Settlement settlement) {
        return settlement.getTerm() < 35;
    }

    /** SETTLE_06: score >= 36. */
    boolean rule6Score(Settlement settlement) {
        return settlement.getScore() >= 36;
    }

    /** SETTLE_07: feeAmount > 500. */
    boolean rule7FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_08: attempts > 36. */
    boolean rule8Attempts(Settlement settlement) {
        return settlement.getAttempts() > 36;
    }

    /** SETTLE_09: limitAmount > 5000. */
    boolean rule9LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_10: priority < 26. */
    boolean rule10Priority(Settlement settlement) {
        return settlement.getPriority() < 26;
    }

    /** SETTLE_11: ratePercent < 13.6. */
    boolean rule11RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("13.6")) < 0;
    }

    /** SETTLE_12: amount >= 5000. */
    boolean rule12Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_13: term < 31. */
    boolean rule13Term(Settlement settlement) {
        return settlement.getTerm() < 31;
    }

    /** SETTLE_14: score < 29. */
    boolean rule14Score(Settlement settlement) {
        return settlement.getScore() < 29;
    }

    /** SETTLE_15: feeAmount > 5000. */
    boolean rule15FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_16: attempts >= 9. */
    boolean rule16Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 9;
    }

    /** SETTLE_17: limitAmount < 2500. */
    boolean rule17LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_18: priority < 12. */
    boolean rule18Priority(Settlement settlement) {
        return settlement.getPriority() < 12;
    }

    /** SETTLE_19: ratePercent > 17.95. */
    boolean rule19RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("17.95")) > 0;
    }

    /** SETTLE_20: amount >= 250. */
    boolean rule20Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SETTLE_21: term > 39. */
    boolean rule21Term(Settlement settlement) {
        return settlement.getTerm() > 39;
    }

    /** SETTLE_22: score >= 39. */
    boolean rule22Score(Settlement settlement) {
        return settlement.getScore() >= 39;
    }
}
