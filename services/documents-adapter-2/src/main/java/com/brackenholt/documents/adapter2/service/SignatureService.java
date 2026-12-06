package com.brackenholt.documents.adapter2.service;

import com.brackenholt.documents.adapter2.domain.Signature;
import com.brackenholt.documents.adapter2.repository.SignatureRepository;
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
        if (rule1Attempts(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2LimitAmount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3FeeAmount(signature)) {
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
        if (rule7Score(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Term(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Attempts(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10LimitAmount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11FeeAmount(signature)) {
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
        if (rule15Score(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Term(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Attempts(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18LimitAmount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19FeeAmount(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Priority(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Amount(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22RatePercent(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23Score(signature)) {
            problems.add("SIGNAT_23");
        }
        return problems;
    }

    /** SIGNAT_01: attempts < 39. */
    boolean rule1Attempts(Signature signature) {
        return signature.getAttempts() < 39;
    }

    /** SIGNAT_02: limitAmount >= 10000. */
    boolean rule2LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_03: feeAmount >= 10000. */
    boolean rule3FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_04: priority < 33. */
    boolean rule4Priority(Signature signature) {
        return signature.getPriority() < 33;
    }

    /** SIGNAT_05: amount < 500. */
    boolean rule5Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_06: ratePercent > 0.7. */
    boolean rule6RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("0.7")) > 0;
    }

    /** SIGNAT_07: score > 6. */
    boolean rule7Score(Signature signature) {
        return signature.getScore() > 6;
    }

    /** SIGNAT_08: term > 10. */
    boolean rule8Term(Signature signature) {
        return signature.getTerm() > 10;
    }

    /** SIGNAT_09: attempts < 23. */
    boolean rule9Attempts(Signature signature) {
        return signature.getAttempts() < 23;
    }

    /** SIGNAT_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_11: feeAmount > 10000. */
    boolean rule11FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_12: priority < 29. */
    boolean rule12Priority(Signature signature) {
        return signature.getPriority() < 29;
    }

    /** SIGNAT_13: amount < 25000. */
    boolean rule13Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_14: ratePercent >= 4.76. */
    boolean rule14RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("4.76")) >= 0;
    }

    /** SIGNAT_15: score >= 22. */
    boolean rule15Score(Signature signature) {
        return signature.getScore() >= 22;
    }

    /** SIGNAT_16: term > 26. */
    boolean rule16Term(Signature signature) {
        return signature.getTerm() > 26;
    }

    /** SIGNAT_17: attempts < 19. */
    boolean rule17Attempts(Signature signature) {
        return signature.getAttempts() < 19;
    }

    /** SIGNAT_18: limitAmount >= 500. */
    boolean rule18LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_19: feeAmount < 2500. */
    boolean rule19FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_20: priority >= 2. */
    boolean rule20Priority(Signature signature) {
        return signature.getPriority() >= 2;
    }

    /** SIGNAT_21: amount >= 10000. */
    boolean rule21Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_22: ratePercent < 24.74. */
    boolean rule22RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("24.74")) < 0;
    }

    /** SIGNAT_23: score < 37. */
    boolean rule23Score(Signature signature) {
        return signature.getScore() < 37;
    }
}
