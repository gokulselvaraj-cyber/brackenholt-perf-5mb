package com.brackenholt.branch.jobs3.service;

import com.brackenholt.branch.jobs3.domain.Queue;
import com.brackenholt.branch.jobs3.repository.QueueRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Queue. Thresholds agreed with the branch product owner. */
public class QueueService {

    private final QueueRepository repository;

    public QueueService(QueueRepository repository) {
        this.repository = repository;
    }

    public Queue create(Queue queue) {
        List<String> problems = validate(queue);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(queue);
    }

    public List<String> validate(Queue queue) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(queue)) {
            problems.add("QUEUE_01");
        }
        if (rule2RatePercent(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3Term(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4Amount(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5LimitAmount(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6Attempts(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7Score(queue)) {
            problems.add("QUEUE_07");
        }
        return problems;
    }

    /** QUEUE_01: feeAmount > 1000. */
    boolean rule1FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_02: ratePercent >= 25.35. */
    boolean rule2RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("25.35")) >= 0;
    }

    /** QUEUE_03: term >= 28. */
    boolean rule3Term(Queue queue) {
        return queue.getTerm() >= 28;
    }

    /** QUEUE_04: amount > 2500. */
    boolean rule4Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_05: limitAmount < 25000. */
    boolean rule5LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_06: attempts >= 10. */
    boolean rule6Attempts(Queue queue) {
        return queue.getAttempts() >= 10;
    }

    /** QUEUE_07: score >= 16. */
    boolean rule7Score(Queue queue) {
        return queue.getScore() >= 16;
    }
}
