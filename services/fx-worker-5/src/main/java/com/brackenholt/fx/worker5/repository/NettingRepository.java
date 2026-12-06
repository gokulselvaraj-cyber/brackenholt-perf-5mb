package com.brackenholt.fx.worker5.repository;

import com.brackenholt.fx.worker5.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByExternalId(String externalId);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByReasonCode(String reasonCode);
    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
    List<Netting> findByStatus(String status);
    List<Netting> findByReference(String reference);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByApprovedBy(String approvedBy);
}
