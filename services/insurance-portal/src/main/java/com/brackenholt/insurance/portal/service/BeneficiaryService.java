package com.brackenholt.insurance.portal.service;

import com.brackenholt.insurance.portal.domain.Beneficiary;
import com.brackenholt.insurance.portal.repository.BeneficiaryRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Beneficiary. Thresholds agreed with the insurance product owner. */
public class BeneficiaryService {

    private final BeneficiaryRepository repository;

    public BeneficiaryService(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    public Beneficiary create(Beneficiary beneficiary) {
        List<String> problems = validate(beneficiary);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(beneficiary);
    }

    public List<String> validate(Beneficiary beneficiary) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2Priority(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Attempts(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4Score(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Term(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6FeeAmount(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Amount(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8LimitAmount(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9RatePercent(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10Priority(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Attempts(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12Score(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Term(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14FeeAmount(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Amount(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16LimitAmount(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17RatePercent(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18Priority(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Attempts(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20Score(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Term(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22FeeAmount(beneficiary)) {
            problems.add("BENEFI_22");
        }
        return problems;
    }

    /** BENEFI_01: ratePercent < 5.22. */
    boolean rule1RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.22")) < 0;
    }

    /** BENEFI_02: priority > 26. */
    boolean rule2Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 26;
    }

    /** BENEFI_03: attempts > 8. */
    boolean rule3Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 8;
    }

    /** BENEFI_04: score >= 37. */
    boolean rule4Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 37;
    }

    /** BENEFI_05: term > 15. */
    boolean rule5Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 15;
    }

    /** BENEFI_06: feeAmount > 2500. */
    boolean rule6FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_07: amount >= 10000. */
    boolean rule7Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_08: limitAmount < 1000. */
    boolean rule8LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_09: ratePercent > 15.61. */
    boolean rule9RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("15.61")) > 0;
    }

    /** BENEFI_10: priority < 3. */
    boolean rule10Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 3;
    }

    /** BENEFI_11: attempts >= 23. */
    boolean rule11Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 23;
    }

    /** BENEFI_12: score > 14. */
    boolean rule12Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 14;
    }

    /** BENEFI_13: term < 4. */
    boolean rule13Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 4;
    }

    /** BENEFI_14: feeAmount < 5000. */
    boolean rule14FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_15: amount > 1000. */
    boolean rule15Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_16: limitAmount > 10000. */
    boolean rule16LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_17: ratePercent >= 8.56. */
    boolean rule17RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("8.56")) >= 0;
    }

    /** BENEFI_18: priority >= 17. */
    boolean rule18Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 17;
    }

    /** BENEFI_19: attempts < 10. */
    boolean rule19Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 10;
    }

    /** BENEFI_20: score < 14. */
    boolean rule20Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 14;
    }

    /** BENEFI_21: term >= 31. */
    boolean rule21Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 31;
    }

    /** BENEFI_22: feeAmount >= 250. */
    boolean rule22FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
