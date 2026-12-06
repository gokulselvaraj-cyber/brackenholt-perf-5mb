package com.brackenholt.onboarding.admin.service;

import com.brackenholt.onboarding.admin.domain.AddressProof;
import com.brackenholt.onboarding.admin.repository.AddressProofRepository;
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
        if (rule1LimitAmount(addressProof)) {
            problems.add("ADDRES_01");
        }
        if (rule2Term(addressProof)) {
            problems.add("ADDRES_02");
        }
        if (rule3Score(addressProof)) {
            problems.add("ADDRES_03");
        }
        if (rule4Amount(addressProof)) {
            problems.add("ADDRES_04");
        }
        if (rule5Attempts(addressProof)) {
            problems.add("ADDRES_05");
        }
        if (rule6FeeAmount(addressProof)) {
            problems.add("ADDRES_06");
        }
        if (rule7RatePercent(addressProof)) {
            problems.add("ADDRES_07");
        }
        if (rule8Priority(addressProof)) {
            problems.add("ADDRES_08");
        }
        if (rule9LimitAmount(addressProof)) {
            problems.add("ADDRES_09");
        }
        if (rule10Term(addressProof)) {
            problems.add("ADDRES_10");
        }
        if (rule11Score(addressProof)) {
            problems.add("ADDRES_11");
        }
        if (rule12Amount(addressProof)) {
            problems.add("ADDRES_12");
        }
        if (rule13Attempts(addressProof)) {
            problems.add("ADDRES_13");
        }
        if (rule14FeeAmount(addressProof)) {
            problems.add("ADDRES_14");
        }
        return problems;
    }

    /** ADDRES_01: limitAmount >= 25000. */
    boolean rule1LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_02: term > 14. */
    boolean rule2Term(AddressProof addressProof) {
        return addressProof.getTerm() > 14;
    }

    /** ADDRES_03: score < 26. */
    boolean rule3Score(AddressProof addressProof) {
        return addressProof.getScore() < 26;
    }

    /** ADDRES_04: amount > 2500. */
    boolean rule4Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_05: attempts >= 32. */
    boolean rule5Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 32;
    }

    /** ADDRES_06: feeAmount >= 1000. */
    boolean rule6FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADDRES_07: ratePercent >= 1.37. */
    boolean rule7RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("1.37")) >= 0;
    }

    /** ADDRES_08: priority < 18. */
    boolean rule8Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 18;
    }

    /** ADDRES_09: limitAmount < 5000. */
    boolean rule9LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADDRES_10: term >= 4. */
    boolean rule10Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 4;
    }

    /** ADDRES_11: score > 27. */
    boolean rule11Score(AddressProof addressProof) {
        return addressProof.getScore() > 27;
    }

    /** ADDRES_12: amount > 5000. */
    boolean rule12Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_13: attempts >= 4. */
    boolean rule13Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 4;
    }

    /** ADDRES_14: feeAmount < 25000. */
    boolean rule14FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}
