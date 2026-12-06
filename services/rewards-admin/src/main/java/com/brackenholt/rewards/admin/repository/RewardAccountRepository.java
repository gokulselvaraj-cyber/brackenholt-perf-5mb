package com.brackenholt.rewards.admin.repository;

import com.brackenholt.rewards.admin.domain.RewardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RewardAccountRepository {

    Optional<RewardAccount> findById(String id);

    RewardAccount save(RewardAccount value);

    List<RewardAccount> findByNote(String note);
    List<RewardAccount> findByDueDate(LocalDate dueDate);
    List<RewardAccount> findByBranchCode(String branchCode);
    List<RewardAccount> findByRiskBand(String riskBand);
    List<RewardAccount> findByStatus(String status);
    List<RewardAccount> findByExpiryDate(LocalDate expiryDate);
    List<RewardAccount> findByCurrency(String currency);
    List<RewardAccount> findByChannel(String channel);
    List<RewardAccount> findByCustomerId(String customerId);
    List<RewardAccount> findByRegion(String region);
    List<RewardAccount> findByExternalId(String externalId);
    List<RewardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<RewardAccount> findByApprovedBy(String approvedBy);
}
