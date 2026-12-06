package com.brackenholt.savings.insights.repository;

import com.brackenholt.savings.insights.domain.Maturity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MaturityRepository {

    Optional<Maturity> findById(String id);

    Maturity save(Maturity value);

    List<Maturity> findByRegion(String region);
    List<Maturity> findByNote(String note);
    List<Maturity> findByApprovedBy(String approvedBy);
    List<Maturity> findByBranchCode(String branchCode);
    List<Maturity> findByReasonCode(String reasonCode);
    List<Maturity> findByChannel(String channel);
    List<Maturity> findByCustomerId(String customerId);
    List<Maturity> findByRiskBand(String riskBand);
    List<Maturity> findByProductCode(String productCode);
    List<Maturity> findByReference(String reference);
    List<Maturity> findByAccountId(String accountId);
    List<Maturity> findByStatus(String status);
    List<Maturity> findByCurrency(String currency);
}
