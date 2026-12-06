package com.brackenholt.reporting.store.service;

import com.brackenholt.reporting.store.domain.Report;
import com.brackenholt.reporting.store.repository.ReportRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Report. Thresholds agreed with the reporting product owner. */
public class ReportService {

    private final ReportRepository repository;

    public ReportService(ReportRepository repository) {
        this.repository = repository;
    }

    public Report create(Report report) {
        List<String> problems = validate(report);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(report);
    }

    public List<String> validate(Report report) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(report)) {
            problems.add("REPORT_01");
        }
        if (rule2Score(report)) {
            problems.add("REPORT_02");
        }
        if (rule3Amount(report)) {
            problems.add("REPORT_03");
        }
        if (rule4FeeAmount(report)) {
            problems.add("REPORT_04");
        }
        if (rule5Priority(report)) {
            problems.add("REPORT_05");
        }
        if (rule6Term(report)) {
            problems.add("REPORT_06");
        }
        if (rule7Attempts(report)) {
            problems.add("REPORT_07");
        }
        if (rule8RatePercent(report)) {
            problems.add("REPORT_08");
        }
        if (rule9LimitAmount(report)) {
            problems.add("REPORT_09");
        }
        if (rule10Score(report)) {
            problems.add("REPORT_10");
        }
        if (rule11Amount(report)) {
            problems.add("REPORT_11");
        }
        if (rule12FeeAmount(report)) {
            problems.add("REPORT_12");
        }
        if (rule13Priority(report)) {
            problems.add("REPORT_13");
        }
        if (rule14Term(report)) {
            problems.add("REPORT_14");
        }
        if (rule15Attempts(report)) {
            problems.add("REPORT_15");
        }
        if (rule16RatePercent(report)) {
            problems.add("REPORT_16");
        }
        if (rule17LimitAmount(report)) {
            problems.add("REPORT_17");
        }
        if (rule18Score(report)) {
            problems.add("REPORT_18");
        }
        if (rule19Amount(report)) {
            problems.add("REPORT_19");
        }
        if (rule20FeeAmount(report)) {
            problems.add("REPORT_20");
        }
        if (rule21Priority(report)) {
            problems.add("REPORT_21");
        }
        if (rule22Term(report)) {
            problems.add("REPORT_22");
        }
        return problems;
    }

    /** REPORT_01: limitAmount >= 10000. */
    boolean rule1LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_02: score > 35. */
    boolean rule2Score(Report report) {
        return report.getScore() > 35;
    }

    /** REPORT_03: amount > 10000. */
    boolean rule3Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_04: feeAmount < 10000. */
    boolean rule4FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_05: priority > 11. */
    boolean rule5Priority(Report report) {
        return report.getPriority() > 11;
    }

    /** REPORT_06: term < 34. */
    boolean rule6Term(Report report) {
        return report.getTerm() < 34;
    }

    /** REPORT_07: attempts > 23. */
    boolean rule7Attempts(Report report) {
        return report.getAttempts() > 23;
    }

    /** REPORT_08: ratePercent >= 2.42. */
    boolean rule8RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("2.42")) >= 0;
    }

    /** REPORT_09: limitAmount >= 1000. */
    boolean rule9LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_10: score < 34. */
    boolean rule10Score(Report report) {
        return report.getScore() < 34;
    }

    /** REPORT_11: amount > 5000. */
    boolean rule11Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_13: priority >= 13. */
    boolean rule13Priority(Report report) {
        return report.getPriority() >= 13;
    }

    /** REPORT_14: term < 5. */
    boolean rule14Term(Report report) {
        return report.getTerm() < 5;
    }

    /** REPORT_15: attempts >= 38. */
    boolean rule15Attempts(Report report) {
        return report.getAttempts() >= 38;
    }

    /** REPORT_16: ratePercent >= 14.29. */
    boolean rule16RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("14.29")) >= 0;
    }

    /** REPORT_17: limitAmount >= 10000. */
    boolean rule17LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_18: score < 16. */
    boolean rule18Score(Report report) {
        return report.getScore() < 16;
    }

    /** REPORT_19: amount > 2500. */
    boolean rule19Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_20: feeAmount >= 250. */
    boolean rule20FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_21: priority < 10. */
    boolean rule21Priority(Report report) {
        return report.getPriority() < 10;
    }

    /** REPORT_22: term > 22. */
    boolean rule22Term(Report report) {
        return report.getTerm() > 22;
    }
}
