package com.brackenholt.documents.adapter.service;

import com.brackenholt.documents.adapter.domain.Signature;
import com.brackenholt.documents.adapter.repository.SignatureRepository;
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
        if (rule2Amount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Priority(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4RatePercent(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Score(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6LimitAmount(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7Term(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8FeeAmount(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Attempts(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Amount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Priority(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12RatePercent(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Score(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14LimitAmount(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15Term(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16FeeAmount(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Attempts(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Amount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Priority(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20RatePercent(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Score(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22LimitAmount(signature)) {
            problems.add("SIGNAT_22");
        }
        return problems;
    }

    /** SIGNAT_01: attempts > 5. */
    boolean rule1Attempts(Signature signature) {
        return signature.getAttempts() > 5;
    }

    /** SIGNAT_02: amount < 500. */
    boolean rule2Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_03: priority < 5. */
    boolean rule3Priority(Signature signature) {
        return signature.getPriority() < 5;
    }

    /** SIGNAT_04: ratePercent < 21.16. */
    boolean rule4RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.16")) < 0;
    }

    /** SIGNAT_05: score < 11. */
    boolean rule5Score(Signature signature) {
        return signature.getScore() < 11;
    }

    /** SIGNAT_06: limitAmount >= 10000. */
    boolean rule6LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_07: term < 38. */
    boolean rule7Term(Signature signature) {
        return signature.getTerm() < 38;
    }

    /** SIGNAT_08: feeAmount < 25000. */
    boolean rule8FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_09: attempts > 40. */
    boolean rule9Attempts(Signature signature) {
        return signature.getAttempts() > 40;
    }

    /** SIGNAT_10: amount >= 25000. */
    boolean rule10Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_11: priority > 20. */
    boolean rule11Priority(Signature signature) {
        return signature.getPriority() > 20;
    }

    /** SIGNAT_12: ratePercent < 16.16. */
    boolean rule12RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("16.16")) < 0;
    }

    /** SIGNAT_13: score > 16. */
    boolean rule13Score(Signature signature) {
        return signature.getScore() > 16;
    }

    /** SIGNAT_14: limitAmount >= 1000. */
    boolean rule14LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_15: term > 18. */
    boolean rule15Term(Signature signature) {
        return signature.getTerm() > 18;
    }

    /** SIGNAT_16: feeAmount < 25000. */
    boolean rule16FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_17: attempts >= 40. */
    boolean rule17Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_18: amount > 1000. */
    boolean rule18Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_19: priority > 3. */
    boolean rule19Priority(Signature signature) {
        return signature.getPriority() > 3;
    }

    /** SIGNAT_20: ratePercent >= 18.2. */
    boolean rule20RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("18.2")) >= 0;
    }

    /** SIGNAT_21: score < 14. */
    boolean rule21Score(Signature signature) {
        return signature.getScore() < 14;
    }

    /** SIGNAT_22: limitAmount > 2500. */
    boolean rule22LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}
