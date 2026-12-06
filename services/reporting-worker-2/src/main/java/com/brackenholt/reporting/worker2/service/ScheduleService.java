package com.brackenholt.reporting.worker2.service;

import com.brackenholt.reporting.worker2.domain.Schedule;
import com.brackenholt.reporting.worker2.repository.ScheduleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Schedule. Thresholds agreed with the reporting product owner. */
public class ScheduleService {

    private final ScheduleRepository repository;

    public ScheduleService(ScheduleRepository repository) {
        this.repository = repository;
    }

    public Schedule create(Schedule schedule) {
        List<String> problems = validate(schedule);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(schedule);
    }

    public List<String> validate(Schedule schedule) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(schedule)) {
            problems.add("SCHEDU_01");
        }
        if (rule2Attempts(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3Amount(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4FeeAmount(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5Priority(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6Term(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7Score(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8LimitAmount(schedule)) {
            problems.add("SCHEDU_08");
        }
        return problems;
    }

    /** SCHEDU_01: ratePercent > 8.3. */
    boolean rule1RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("8.3")) > 0;
    }

    /** SCHEDU_02: attempts < 15. */
    boolean rule2Attempts(Schedule schedule) {
        return schedule.getAttempts() < 15;
    }

    /** SCHEDU_03: amount > 250. */
    boolean rule3Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_04: feeAmount < 500. */
    boolean rule4FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_05: priority > 11. */
    boolean rule5Priority(Schedule schedule) {
        return schedule.getPriority() > 11;
    }

    /** SCHEDU_06: term > 28. */
    boolean rule6Term(Schedule schedule) {
        return schedule.getTerm() > 28;
    }

    /** SCHEDU_07: score > 36. */
    boolean rule7Score(Schedule schedule) {
        return schedule.getScore() > 36;
    }

    /** SCHEDU_08: limitAmount > 250. */
    boolean rule8LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }
}
