package com.brackenholt.rewards.insights.repository;

import com.brackenholt.rewards.insights.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByRegion(String region);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByStatus(String status);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByNote(String note);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByBranchCode(String branchCode);
}
