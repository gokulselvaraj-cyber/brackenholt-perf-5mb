package com.brackenholt.rewards.admin.service;

import com.brackenholt.rewards.admin.domain.RewardAccount;
import com.brackenholt.rewards.admin.repository.RewardAccountRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RewardAccount. Thresholds agreed with the rewards product owner. */
public class RewardAccountService {

    private final RewardAccountRepository repository;

    public RewardAccountService(RewardAccountRepository repository) {
        this.repository = repository;
    }

    public RewardAccount create(RewardAccount rewardAccount) {
        List<String> problems = validate(rewardAccount);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(rewardAccount);
    }

    public List<String> validate(RewardAccount rewardAccount) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(rewardAccount)) {
            problems.add("REWARD_01");
        }
        if (rule2FeeAmount(rewardAccount)) {
            problems.add("REWARD_02");
        }
        if (rule3Score(rewardAccount)) {
            problems.add("REWARD_03");
        }
        if (rule4Priority(rewardAccount)) {
            problems.add("REWARD_04");
        }
        if (rule5LimitAmount(rewardAccount)) {
            problems.add("REWARD_05");
        }
        if (rule6Term(rewardAccount)) {
            problems.add("REWARD_06");
        }
        if (rule7Attempts(rewardAccount)) {
            problems.add("REWARD_07");
        }
        if (rule8Amount(rewardAccount)) {
            problems.add("REWARD_08");
        }
        if (rule9RatePercent(rewardAccount)) {
            problems.add("REWARD_09");
        }
        if (rule10FeeAmount(rewardAccount)) {
            problems.add("REWARD_10");
        }
        if (rule11Score(rewardAccount)) {
            problems.add("REWARD_11");
        }
        if (rule12Priority(rewardAccount)) {
            problems.add("REWARD_12");
        }
        if (rule13LimitAmount(rewardAccount)) {
            problems.add("REWARD_13");
        }
        if (rule14Term(rewardAccount)) {
            problems.add("REWARD_14");
        }
        return problems;
    }

    /** REWARD_01: ratePercent > 20.77. */
    boolean rule1RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("20.77")) > 0;
    }

    /** REWARD_02: feeAmount >= 25000. */
    boolean rule2FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_03: score > 12. */
    boolean rule3Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 12;
    }

    /** REWARD_04: priority >= 30. */
    boolean rule4Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 30;
    }

    /** REWARD_05: limitAmount < 2500. */
    boolean rule5LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_06: term > 29. */
    boolean rule6Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 29;
    }

    /** REWARD_07: attempts > 8. */
    boolean rule7Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 8;
    }

    /** REWARD_08: amount < 10000. */
    boolean rule8Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_09: ratePercent >= 26.59. */
    boolean rule9RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("26.59")) >= 0;
    }

    /** REWARD_10: feeAmount < 10000. */
    boolean rule10FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_11: score < 32. */
    boolean rule11Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 32;
    }

    /** REWARD_12: priority > 22. */
    boolean rule12Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 22;
    }

    /** REWARD_13: limitAmount < 250. */
    boolean rule13LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REWARD_14: term < 29. */
    boolean rule14Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 29;
    }
}
