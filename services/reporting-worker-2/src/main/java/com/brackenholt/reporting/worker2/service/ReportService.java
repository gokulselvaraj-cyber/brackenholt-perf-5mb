package com.brackenholt.reporting.worker2.service;

import com.brackenholt.reporting.worker2.domain.Report;
import com.brackenholt.reporting.worker2.repository.ReportRepository;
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
        if (rule1Priority(report)) {
            problems.add("REPORT_01");
        }
        if (rule2FeeAmount(report)) {
            problems.add("REPORT_02");
        }
        if (rule3Attempts(report)) {
            problems.add("REPORT_03");
        }
        if (rule4Score(report)) {
            problems.add("REPORT_04");
        }
        if (rule5LimitAmount(report)) {
            problems.add("REPORT_05");
        }
        if (rule6RatePercent(report)) {
            problems.add("REPORT_06");
        }
        if (rule7Amount(report)) {
            problems.add("REPORT_07");
        }
        return problems;
    }

    /** REPORT_01: priority < 19. */
    boolean rule1Priority(Report report) {
        return report.getPriority() < 19;
    }

    /** REPORT_02: feeAmount > 25000. */
    boolean rule2FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_03: attempts < 12. */
    boolean rule3Attempts(Report report) {
        return report.getAttempts() < 12;
    }

    /** REPORT_04: score < 15. */
    boolean rule4Score(Report report) {
        return report.getScore() < 15;
    }

    /** REPORT_05: limitAmount < 2500. */
    boolean rule5LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_06: ratePercent > 19.12. */
    boolean rule6RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("19.12")) > 0;
    }

    /** REPORT_07: amount < 1000. */
    boolean rule7Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
