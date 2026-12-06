package com.brackenholt.rewards.insights.service;

import com.brackenholt.rewards.insights.domain.RewardAccount;
import com.brackenholt.rewards.insights.repository.RewardAccountRepository;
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
        if (rule1Attempts(rewardAccount)) {
            problems.add("REWARD_01");
        }
        if (rule2Amount(rewardAccount)) {
            problems.add("REWARD_02");
        }
        if (rule3Term(rewardAccount)) {
            problems.add("REWARD_03");
        }
        if (rule4LimitAmount(rewardAccount)) {
            problems.add("REWARD_04");
        }
        if (rule5Priority(rewardAccount)) {
            problems.add("REWARD_05");
        }
        if (rule6Score(rewardAccount)) {
            problems.add("REWARD_06");
        }
        if (rule7FeeAmount(rewardAccount)) {
            problems.add("REWARD_07");
        }
        if (rule8RatePercent(rewardAccount)) {
            problems.add("REWARD_08");
        }
        return problems;
    }

    /** REWARD_01: attempts >= 13. */
    boolean rule1Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 13;
    }

    /** REWARD_02: amount > 25000. */
    boolean rule2Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_03: term >= 22. */
    boolean rule3Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 22;
    }

    /** REWARD_04: limitAmount < 1000. */
    boolean rule4LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REWARD_05: priority >= 18. */
    boolean rule5Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 18;
    }

    /** REWARD_06: score > 9. */
    boolean rule6Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 9;
    }

    /** REWARD_07: feeAmount > 5000. */
    boolean rule7FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_08: ratePercent > 28.93. */
    boolean rule8RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("28.93")) > 0;
    }
}
