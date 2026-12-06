package com.brackenholt.fx.batch.repository;

import com.brackenholt.fx.batch.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByNote(String note);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByReasonCode(String reasonCode);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
    List<Netting> findByRegion(String region);
    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByChannel(String channel);
    List<Netting> findByReference(String reference);
    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByProductCode(String productCode);
}
