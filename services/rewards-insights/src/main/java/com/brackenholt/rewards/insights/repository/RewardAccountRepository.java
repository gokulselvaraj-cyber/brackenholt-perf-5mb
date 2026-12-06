package com.brackenholt.rewards.insights.repository;

import com.brackenholt.rewards.insights.domain.RewardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RewardAccountRepository {

    Optional<RewardAccount> findById(String id);

    RewardAccount save(RewardAccount value);

    List<RewardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<RewardAccount> findByReasonCode(String reasonCode);
    List<RewardAccount> findByCustomerId(String customerId);
    List<RewardAccount> findByApprovedBy(String approvedBy);
    List<RewardAccount> findByDueDate(LocalDate dueDate);
    List<RewardAccount> findByRiskBand(String riskBand);
    List<RewardAccount> findByNote(String note);
    List<RewardAccount> findByRegion(String region);
    List<RewardAccount> findByReference(String reference);
    List<RewardAccount> findByStatus(String status);
    List<RewardAccount> findByChannel(String channel);
}
