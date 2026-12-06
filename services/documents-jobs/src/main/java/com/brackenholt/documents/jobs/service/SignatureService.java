package com.brackenholt.documents.jobs.service;

import com.brackenholt.documents.jobs.domain.Signature;
import com.brackenholt.documents.jobs.repository.SignatureRepository;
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
        if (rule1Amount(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2Term(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Priority(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4FeeAmount(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Score(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6RatePercent(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7LimitAmount(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Attempts(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Amount(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Term(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Priority(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12FeeAmount(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Score(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14RatePercent(signature)) {
            problems.add("SIGNAT_14");
        }
        return problems;
    }

    /** SIGNAT_01: amount > 1000. */
    boolean rule1Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_02: term < 37. */
    boolean rule2Term(Signature signature) {
        return signature.getTerm() < 37;
    }

    /** SIGNAT_03: priority >= 21. */
    boolean rule3Priority(Signature signature) {
        return signature.getPriority() >= 21;
    }

    /** SIGNAT_04: feeAmount > 500. */
    boolean rule4FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_05: score > 39. */
    boolean rule5Score(Signature signature) {
        return signature.getScore() > 39;
    }

    /** SIGNAT_06: ratePercent > 14.75. */
    boolean rule6RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("14.75")) > 0;
    }

    /** SIGNAT_07: limitAmount > 2500. */
    boolean rule7LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_08: attempts >= 12. */
    boolean rule8Attempts(Signature signature) {
        return signature.getAttempts() >= 12;
    }

    /** SIGNAT_09: amount < 25000. */
    boolean rule9Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_10: term < 40. */
    boolean rule10Term(Signature signature) {
        return signature.getTerm() < 40;
    }

    /** SIGNAT_11: priority < 10. */
    boolean rule11Priority(Signature signature) {
        return signature.getPriority() < 10;
    }

    /** SIGNAT_12: feeAmount >= 2500. */
    boolean rule12FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_13: score >= 22. */
    boolean rule13Score(Signature signature) {
        return signature.getScore() >= 22;
    }

    /** SIGNAT_14: ratePercent < 9.21. */
    boolean rule14RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("9.21")) < 0;
    }
}
