package com.brackenholt.documents.admin.service;

import com.brackenholt.documents.admin.domain.Signature;
import com.brackenholt.documents.admin.repository.SignatureRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Signature. Thresholds agreed with the documents product owner. */
public class SignatureService {

    private final SignatureRepository repository;

    public SignatureService(SignatureRepository repository) {
        this.repository = repository;
    }

    public Signature create(Signature signature) {
        List<String> problems = validate(signature);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(signature);
    }

    public List<String> validate(Signature signature) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2LimitAmount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Attempts(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Priority(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Amount(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6RatePercent(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7FeeAmount(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Score(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Term(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10LimitAmount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Attempts(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Priority(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Amount(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14RatePercent(signature)) {
            problems.add("SIGNAT_14");
        }
        return problems;
    }

    /** SIGNAT_01: term >= 25. */
    boolean rule1Term(Signature signature) {
        return signature.getTerm() >= 25;
    }

    /** SIGNAT_02: limitAmount > 25000. */
    boolean rule2LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_03: attempts > 6. */
    boolean rule3Attempts(Signature signature) {
        return signature.getAttempts() > 6;
    }

    /** SIGNAT_04: priority < 25. */
    boolean rule4Priority(Signature signature) {
        return signature.getPriority() < 25;
    }

    /** SIGNAT_05: amount > 25000. */
    boolean rule5Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_06: ratePercent > 21.02. */
    boolean rule6RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.02")) > 0;
    }

    /** SIGNAT_07: feeAmount > 10000. */
    boolean rule7FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_08: score > 24. */
    boolean rule8Score(Signature signature) {
        return signature.getScore() > 24;
    }

    /** SIGNAT_09: term > 16. */
    boolean rule9Term(Signature signature) {
        return signature.getTerm() > 16;
    }

    /** SIGNAT_10: limitAmount > 500. */
    boolean rule10LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_11: attempts < 20. */
    boolean rule11Attempts(Signature signature) {
        return signature.getAttempts() < 20;
    }

    /** SIGNAT_12: priority > 38. */
    boolean rule12Priority(Signature signature) {
        return signature.getPriority() > 38;
    }

    /** SIGNAT_13: amount < 2500. */
    boolean rule13Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_14: ratePercent < 10.33. */
    boolean rule14RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.33")) < 0;
    }
}
