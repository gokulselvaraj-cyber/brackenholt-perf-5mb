package com.brackenholt.lending.adapter2.repository;

import com.brackenholt.lending.adapter2.domain.LoanApplication;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanApplicationRepository {

    Optional<LoanApplication> findById(String id);

    LoanApplication save(LoanApplication value);

    List<LoanApplication> findByApprovedBy(String approvedBy);
    List<LoanApplication> findByCurrency(String currency);
    List<LoanApplication> findByChannel(String channel);
    List<LoanApplication> findByExternalId(String externalId);
    List<LoanApplication> findByRiskBand(String riskBand);
    List<LoanApplication> findByExpiryDate(LocalDate expiryDate);
    List<LoanApplication> findByRegion(String region);
    List<LoanApplication> findByReasonCode(String reasonCode);
    List<LoanApplication> findByReference(String reference);
    List<LoanApplication> findByProductCode(String productCode);
    List<LoanApplication> findByStatus(String status);
}
