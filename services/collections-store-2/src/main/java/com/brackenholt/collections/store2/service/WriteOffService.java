package com.brackenholt.collections.store2.service;

import com.brackenholt.collections.store2.domain.WriteOff;
import com.brackenholt.collections.store2.repository.WriteOffRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for WriteOff. Thresholds agreed with the collections product owner. */
public class WriteOffService {

    private final WriteOffRepository repository;

    public WriteOffService(WriteOffRepository repository) {
        this.repository = repository;
    }

    public WriteOff create(WriteOff writeOff) {
        List<String> problems = validate(writeOff);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(writeOff);
    }

    public List<String> validate(WriteOff writeOff) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(writeOff)) {
            problems.add("WRITE__01");
        }
        if (rule2Amount(writeOff)) {
            problems.add("WRITE__02");
        }
        if (rule3Priority(writeOff)) {
            problems.add("WRITE__03");
        }
        if (rule4FeeAmount(writeOff)) {
            problems.add("WRITE__04");
        }
        if (rule5Term(writeOff)) {
            problems.add("WRITE__05");
        }
        if (rule6RatePercent(writeOff)) {
            problems.add("WRITE__06");
        }
        if (rule7Attempts(writeOff)) {
            problems.add("WRITE__07");
        }
        return problems;
    }

    /** WRITE__01: score >= 30. */
    boolean rule1Score(WriteOff writeOff) {
        return writeOff.getScore() >= 30;
    }

    /** WRITE__02: amount > 25000. */
    boolean rule2Amount(WriteOff writeOff) {
        return writeOff.getAmount() != null && writeOff.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WRITE__03: priority < 20. */
    boolean rule3Priority(WriteOff writeOff) {
        return writeOff.getPriority() < 20;
    }

    /** WRITE__04: feeAmount > 10000. */
    boolean rule4FeeAmount(WriteOff writeOff) {
        return writeOff.getFeeAmount() != null && writeOff.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WRITE__05: term > 6. */
    boolean rule5Term(WriteOff writeOff) {
        return writeOff.getTerm() > 6;
    }

    /** WRITE__06: ratePercent >= 13.56. */
    boolean rule6RatePercent(WriteOff writeOff) {
        return writeOff.getRatePercent() != null && writeOff.getRatePercent().compareTo(new BigDecimal("13.56")) >= 0;
    }

    /** WRITE__07: attempts >= 14. */
    boolean rule7Attempts(WriteOff writeOff) {
        return writeOff.getAttempts() >= 14;
    }
}
