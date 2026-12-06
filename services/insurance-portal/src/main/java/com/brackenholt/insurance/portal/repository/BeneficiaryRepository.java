package com.brackenholt.insurance.portal.repository;

import com.brackenholt.insurance.portal.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
}
