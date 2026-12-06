package com.brackenholt.mortgages.gateway.repository;

import com.brackenholt.mortgages.gateway.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByNote(String note);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByApprovedBy(String approvedBy);
}
