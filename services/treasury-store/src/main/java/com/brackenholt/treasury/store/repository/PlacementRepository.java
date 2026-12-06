package com.brackenholt.treasury.store.repository;

import com.brackenholt.treasury.store.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByChannel(String channel);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByReference(String reference);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByExternalId(String externalId);
    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByDueDate(LocalDate dueDate);
}
