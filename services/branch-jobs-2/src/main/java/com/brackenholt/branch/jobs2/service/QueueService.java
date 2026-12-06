package com.brackenholt.branch.jobs2.service;

import com.brackenholt.branch.jobs2.domain.Queue;
import com.brackenholt.branch.jobs2.repository.QueueRepository;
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
        if (rule2Priority(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3LimitAmount(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4RatePercent(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5Amount(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6Term(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7Score(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8Attempts(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9FeeAmount(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10Priority(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11LimitAmount(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12RatePercent(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13Amount(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14Term(queue)) {
            problems.add("QUEUE_14");
        }
        if (rule15Score(queue)) {
            problems.add("QUEUE_15");
        }
        if (rule16Attempts(queue)) {
            problems.add("QUEUE_16");
        }
        if (rule17FeeAmount(queue)) {
            problems.add("QUEUE_17");
        }
        if (rule18Priority(queue)) {
            problems.add("QUEUE_18");
        }
        if (rule19LimitAmount(queue)) {
            problems.add("QUEUE_19");
        }
        if (rule20RatePercent(queue)) {
            problems.add("QUEUE_20");
        }
        if (rule21Amount(queue)) {
            problems.add("QUEUE_21");
        }
        if (rule22Term(queue)) {
            problems.add("QUEUE_22");
        }
        return problems;
    }

    /** QUEUE_01: feeAmount > 5000. */
    boolean rule1FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_02: priority > 2. */
    boolean rule2Priority(Queue queue) {
        return queue.getPriority() > 2;
    }

    /** QUEUE_03: limitAmount < 250. */
    boolean rule3LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_04: ratePercent < 14.58. */
    boolean rule4RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("14.58")) < 0;
    }

    /** QUEUE_05: amount > 2500. */
    boolean rule5Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_06: term >= 4. */
    boolean rule6Term(Queue queue) {
        return queue.getTerm() >= 4;
    }

    /** QUEUE_07: score < 37. */
    boolean rule7Score(Queue queue) {
        return queue.getScore() < 37;
    }

    /** QUEUE_08: attempts > 3. */
    boolean rule8Attempts(Queue queue) {
        return queue.getAttempts() > 3;
    }

    /** QUEUE_09: feeAmount > 500. */
    boolean rule9FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** QUEUE_10: priority >= 38. */
    boolean rule10Priority(Queue queue) {
        return queue.getPriority() >= 38;
    }

    /** QUEUE_11: limitAmount >= 500. */
    boolean rule11LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_12: ratePercent < 15.99. */
    boolean rule12RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("15.99")) < 0;
    }

    /** QUEUE_13: amount >= 500. */
    boolean rule13Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_14: term >= 7. */
    boolean rule14Term(Queue queue) {
        return queue.getTerm() >= 7;
    }

    /** QUEUE_15: score >= 18. */
    boolean rule15Score(Queue queue) {
        return queue.getScore() >= 18;
    }

    /** QUEUE_16: attempts >= 24. */
    boolean rule16Attempts(Queue queue) {
        return queue.getAttempts() >= 24;
    }

    /** QUEUE_17: feeAmount > 1000. */
    boolean rule17FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_18: priority >= 35. */
    boolean rule18Priority(Queue queue) {
        return queue.getPriority() >= 35;
    }

    /** QUEUE_19: limitAmount >= 5000. */
    boolean rule19LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** QUEUE_20: ratePercent < 15.66. */
    boolean rule20RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("15.66")) < 0;
    }

    /** QUEUE_21: amount > 500. */
    boolean rule21Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** QUEUE_22: term > 11. */
    boolean rule22Term(Queue queue) {
        return queue.getTerm() > 11;
    }
}
