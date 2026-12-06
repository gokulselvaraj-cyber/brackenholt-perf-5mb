package com.brackenholt.fraud.ops.service;

import com.brackenholt.fraud.ops.domain.CaseFile;
import com.brackenholt.fraud.ops.repository.CaseFileRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CaseFile. Thresholds agreed with the fraud product owner. */
public class CaseFileService {

    private final CaseFileRepository repository;

    public CaseFileService(CaseFileRepository repository) {
        this.repository = repository;
    }

    public CaseFile create(CaseFile caseFile) {
        List<String> problems = validate(caseFile);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(caseFile);
    }

    public List<String> validate(CaseFile caseFile) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(caseFile)) {
            problems.add("CASE_F_01");
        }
        if (rule2Amount(caseFile)) {
            problems.add("CASE_F_02");
        }
        if (rule3RatePercent(caseFile)) {
            problems.add("CASE_F_03");
        }
        if (rule4LimitAmount(caseFile)) {
            problems.add("CASE_F_04");
        }
        if (rule5Attempts(caseFile)) {
            problems.add("CASE_F_05");
        }
        if (rule6Term(caseFile)) {
            problems.add("CASE_F_06");
        }
        if (rule7Priority(caseFile)) {
            problems.add("CASE_F_07");
        }
        if (rule8Score(caseFile)) {
            problems.add("CASE_F_08");
        }
        if (rule9FeeAmount(caseFile)) {
            problems.add("CASE_F_09");
        }
        if (rule10Amount(caseFile)) {
            problems.add("CASE_F_10");
        }
        if (rule11RatePercent(caseFile)) {
            problems.add("CASE_F_11");
        }
        if (rule12LimitAmount(caseFile)) {
            problems.add("CASE_F_12");
        }
        if (rule13Attempts(caseFile)) {
            problems.add("CASE_F_13");
        }
        if (rule14Term(caseFile)) {
            problems.add("CASE_F_14");
        }
        return problems;
    }

    /** CASE_F_01: feeAmount >= 500. */
    boolean rule1FeeAmount(CaseFile caseFile) {
        return caseFile.getFeeAmount() != null && caseFile.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASE_F_02: amount >= 500. */
    boolean rule2Amount(CaseFile caseFile) {
        return caseFile.getAmount() != null && caseFile.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASE_F_03: ratePercent >= 3.36. */
    boolean rule3RatePercent(CaseFile caseFile) {
        return caseFile.getRatePercent() != null && caseFile.getRatePercent().compareTo(new BigDecimal("3.36")) >= 0;
    }

    /** CASE_F_04: limitAmount >= 25000. */
    boolean rule4LimitAmount(CaseFile caseFile) {
        return caseFile.getLimitAmount() != null && caseFile.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASE_F_05: attempts >= 24. */
    boolean rule5Attempts(CaseFile caseFile) {
        return caseFile.getAttempts() >= 24;
    }

    /** CASE_F_06: term >= 30. */
    boolean rule6Term(CaseFile caseFile) {
        return caseFile.getTerm() >= 30;
    }

    /** CASE_F_07: priority >= 20. */
    boolean rule7Priority(CaseFile caseFile) {
        return caseFile.getPriority() >= 20;
    }

    /** CASE_F_08: score >= 39. */
    boolean rule8Score(CaseFile caseFile) {
        return caseFile.getScore() >= 39;
    }

    /** CASE_F_09: feeAmount > 500. */
    boolean rule9FeeAmount(CaseFile caseFile) {
        return caseFile.getFeeAmount() != null && caseFile.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASE_F_10: amount > 25000. */
    boolean rule10Amount(CaseFile caseFile) {
        return caseFile.getAmount() != null && caseFile.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASE_F_11: ratePercent < 8.64. */
    boolean rule11RatePercent(CaseFile caseFile) {
        return caseFile.getRatePercent() != null && caseFile.getRatePercent().compareTo(new BigDecimal("8.64")) < 0;
    }

    /** CASE_F_12: limitAmount > 25000. */
    boolean rule12LimitAmount(CaseFile caseFile) {
        return caseFile.getLimitAmount() != null && caseFile.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASE_F_13: attempts > 2. */
    boolean rule13Attempts(CaseFile caseFile) {
        return caseFile.getAttempts() > 2;
    }

    /** CASE_F_14: term >= 37. */
    boolean rule14Term(CaseFile caseFile) {
        return caseFile.getTerm() >= 37;
    }
}
