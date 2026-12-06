package com.brackenholt.branch.jobs.service;

import com.brackenholt.branch.jobs.domain.Queue;
import com.brackenholt.branch.jobs.repository.QueueRepository;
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
        if (rule1Term(queue)) {
            problems.add("QUEUE_01");
        }
        if (rule2Attempts(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3Score(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4Priority(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5LimitAmount(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6RatePercent(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7Amount(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8FeeAmount(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9Term(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10Attempts(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11Score(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12Priority(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13LimitAmount(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14RatePercent(queue)) {
            problems.add("QUEUE_14");
        }
        if (rule15Amount(queue)) {
            problems.add("QUEUE_15");
        }
        return problems;
    }

    /** QUEUE_01: term > 6. */
    boolean rule1Term(Queue queue) {
        return queue.getTerm() > 6;
    }

    /** QUEUE_02: attempts >= 3. */
    boolean rule2Attempts(Queue queue) {
        return queue.getAttempts() >= 3;
    }

    /** QUEUE_03: score < 25. */
    boolean rule3Score(Queue queue) {
        return queue.getScore() < 25;
    }

    /** QUEUE_04: priority >= 27. */
    boolean rule4Priority(Queue queue) {
        return queue.getPriority() >= 27;
    }

    /** QUEUE_05: limitAmount >= 5000. */
    boolean rule5LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** QUEUE_06: ratePercent >= 25.78. */
    boolean rule6RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("25.78")) >= 0;
    }

    /** QUEUE_07: amount > 5000. */
    boolean rule7Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_08: feeAmount < 25000. */
    boolean rule8FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_09: term >= 40. */
    boolean rule9Term(Queue queue) {
        return queue.getTerm() >= 40;
    }

    /** QUEUE_10: attempts >= 10. */
    boolean rule10Attempts(Queue queue) {
        return queue.getAttempts() >= 10;
    }

    /** QUEUE_11: score >= 29. */
    boolean rule11Score(Queue queue) {
        return queue.getScore() >= 29;
    }

    /** QUEUE_12: priority < 14. */
    boolean rule12Priority(Queue queue) {
        return queue.getPriority() < 14;
    }

    /** QUEUE_13: limitAmount > 1000. */
    boolean rule13LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_14: ratePercent >= 20.01. */
    boolean rule14RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("20.01")) >= 0;
    }

    /** QUEUE_15: amount < 500. */
    boolean rule15Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) < 0;
    }
}
