package com.brackenholt.branch.api.service;

import com.brackenholt.branch.api.domain.Queue;
import com.brackenholt.branch.api.repository.QueueRepository;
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
        if (rule1Score(queue)) {
            problems.add("QUEUE_01");
        }
        if (rule2Attempts(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3Amount(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4FeeAmount(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5LimitAmount(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6RatePercent(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7Term(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8Priority(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9Score(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10Attempts(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11Amount(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12FeeAmount(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13LimitAmount(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14RatePercent(queue)) {
            problems.add("QUEUE_14");
        }
        return problems;
    }

    /** QUEUE_01: score > 3. */
    boolean rule1Score(Queue queue) {
        return queue.getScore() > 3;
    }

    /** QUEUE_02: attempts >= 4. */
    boolean rule2Attempts(Queue queue) {
        return queue.getAttempts() >= 4;
    }

    /** QUEUE_03: amount >= 25000. */
    boolean rule3Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_04: feeAmount < 1000. */
    boolean rule4FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_05: limitAmount >= 2500. */
    boolean rule5LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** QUEUE_06: ratePercent >= 12.2. */
    boolean rule6RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("12.2")) >= 0;
    }

    /** QUEUE_07: term >= 30. */
    boolean rule7Term(Queue queue) {
        return queue.getTerm() >= 30;
    }

    /** QUEUE_08: priority < 29. */
    boolean rule8Priority(Queue queue) {
        return queue.getPriority() < 29;
    }

    /** QUEUE_09: score > 8. */
    boolean rule9Score(Queue queue) {
        return queue.getScore() > 8;
    }

    /** QUEUE_10: attempts > 34. */
    boolean rule10Attempts(Queue queue) {
        return queue.getAttempts() > 34;
    }

    /** QUEUE_11: amount >= 1000. */
    boolean rule11Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_12: feeAmount > 1000. */
    boolean rule12FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_13: limitAmount < 250. */
    boolean rule13LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_14: ratePercent < 3.98. */
    boolean rule14RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("3.98")) < 0;
    }
}
