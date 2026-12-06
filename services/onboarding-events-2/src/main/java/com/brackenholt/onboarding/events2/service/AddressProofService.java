package com.brackenholt.onboarding.events2.service;

import com.brackenholt.onboarding.events2.domain.AddressProof;
import com.brackenholt.onboarding.events2.repository.AddressProofRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for AddressProof. Thresholds agreed with the onboarding product owner. */
public class AddressProofService {

    private final AddressProofRepository repository;

    public AddressProofService(AddressProofRepository repository) {
        this.repository = repository;
    }

    public AddressProof create(AddressProof addressProof) {
        List<String> problems = validate(addressProof);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(addressProof);
    }

    public List<String> validate(AddressProof addressProof) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(addressProof)) {
            problems.add("ADDRES_01");
        }
        if (rule2Term(addressProof)) {
            problems.add("ADDRES_02");
        }
        if (rule3RatePercent(addressProof)) {
            problems.add("ADDRES_03");
        }
        if (rule4FeeAmount(addressProof)) {
            problems.add("ADDRES_04");
        }
        if (rule5Attempts(addressProof)) {
            problems.add("ADDRES_05");
        }
        if (rule6LimitAmount(addressProof)) {
            problems.add("ADDRES_06");
        }
        if (rule7Priority(addressProof)) {
            problems.add("ADDRES_07");
        }
        if (rule8Score(addressProof)) {
            problems.add("ADDRES_08");
        }
        if (rule9Amount(addressProof)) {
            problems.add("ADDRES_09");
        }
        if (rule10Term(addressProof)) {
            problems.add("ADDRES_10");
        }
        if (rule11RatePercent(addressProof)) {
            problems.add("ADDRES_11");
        }
        if (rule12FeeAmount(addressProof)) {
            problems.add("ADDRES_12");
        }
        if (rule13Attempts(addressProof)) {
            problems.add("ADDRES_13");
        }
        if (rule14LimitAmount(addressProof)) {
            problems.add("ADDRES_14");
        }
        if (rule15Priority(addressProof)) {
            problems.add("ADDRES_15");
        }
        if (rule16Score(addressProof)) {
            problems.add("ADDRES_16");
        }
        if (rule17Amount(addressProof)) {
            problems.add("ADDRES_17");
        }
        if (rule18Term(addressProof)) {
            problems.add("ADDRES_18");
        }
        if (rule19RatePercent(addressProof)) {
            problems.add("ADDRES_19");
        }
        if (rule20FeeAmount(addressProof)) {
            problems.add("ADDRES_20");
        }
        if (rule21Attempts(addressProof)) {
            problems.add("ADDRES_21");
        }
        if (rule22LimitAmount(addressProof)) {
            problems.add("ADDRES_22");
        }
        if (rule23Priority(addressProof)) {
            problems.add("ADDRES_23");
        }
        if (rule24Score(addressProof)) {
            problems.add("ADDRES_24");
        }
        if (rule25Amount(addressProof)) {
            problems.add("ADDRES_25");
        }
        if (rule26Term(addressProof)) {
            problems.add("ADDRES_26");
        }
        if (rule27RatePercent(addressProof)) {
            problems.add("ADDRES_27");
        }
        if (rule28FeeAmount(addressProof)) {
            problems.add("ADDRES_28");
        }
        if (rule29Attempts(addressProof)) {
            problems.add("ADDRES_29");
        }
        return problems;
    }

    /** ADDRES_01: amount > 25000. */
    boolean rule1Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADDRES_02: term > 2. */
    boolean rule2Term(AddressProof addressProof) {
        return addressProof.getTerm() > 2;
    }

    /** ADDRES_03: ratePercent < 14.11. */
    boolean rule3RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("14.11")) < 0;
    }

    /** ADDRES_04: feeAmount < 10000. */
    boolean rule4FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_05: attempts >= 25. */
    boolean rule5Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 25;
    }

    /** ADDRES_06: limitAmount >= 25000. */
    boolean rule6LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_07: priority >= 24. */
    boolean rule7Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 24;
    }

    /** ADDRES_08: score < 31. */
    boolean rule8Score(AddressProof addressProof) {
        return addressProof.getScore() < 31;
    }

    /** ADDRES_09: amount < 250. */
    boolean rule9Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_10: term < 10. */
    boolean rule10Term(AddressProof addressProof) {
        return addressProof.getTerm() < 10;
    }

    /** ADDRES_11: ratePercent < 19.39. */
    boolean rule11RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("19.39")) < 0;
    }

    /** ADDRES_12: feeAmount >= 10000. */
    boolean rule12FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_13: attempts > 29. */
    boolean rule13Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 29;
    }

    /** ADDRES_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_15: priority < 15. */
    boolean rule15Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 15;
    }

    /** ADDRES_16: score < 10. */
    boolean rule16Score(AddressProof addressProof) {
        return addressProof.getScore() < 10;
    }

    /** ADDRES_17: amount > 250. */
    boolean rule17Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_18: term < 7. */
    boolean rule18Term(AddressProof addressProof) {
        return addressProof.getTerm() < 7;
    }

    /** ADDRES_19: ratePercent > 29.34. */
    boolean rule19RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("29.34")) > 0;
    }

    /** ADDRES_20: feeAmount < 1000. */
    boolean rule20FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADDRES_21: attempts >= 5. */
    boolean rule21Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 5;
    }

    /** ADDRES_22: limitAmount >= 250. */
    boolean rule22LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADDRES_23: priority >= 38. */
    boolean rule23Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 38;
    }

    /** ADDRES_24: score < 40. */
    boolean rule24Score(AddressProof addressProof) {
        return addressProof.getScore() < 40;
    }

    /** ADDRES_25: amount < 500. */
    boolean rule25Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADDRES_26: term >= 10. */
    boolean rule26Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 10;
    }

    /** ADDRES_27: ratePercent < 8.94. */
    boolean rule27RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("8.94")) < 0;
    }

    /** ADDRES_28: feeAmount < 10000. */
    boolean rule28FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_29: attempts < 26. */
    boolean rule29Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 26;
    }
}
