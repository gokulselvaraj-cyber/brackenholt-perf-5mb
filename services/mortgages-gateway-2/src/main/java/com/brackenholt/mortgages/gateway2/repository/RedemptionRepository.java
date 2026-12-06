package com.brackenholt.mortgages.gateway2.repository;

import com.brackenholt.mortgages.gateway2.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByNote(String note);
    List<Redemption> findByStatus(String status);
}
