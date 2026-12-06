package com.brackenholt.onboarding.admin.repository;

import com.brackenholt.onboarding.admin.domain.AddressProof;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AddressProofRepository {

    Optional<AddressProof> findById(String id);

    AddressProof save(AddressProof value);

    List<AddressProof> findByCustomerId(String customerId);
    List<AddressProof> findByEffectiveDate(LocalDate effectiveDate);
    List<AddressProof> findByProductCode(String productCode);
    List<AddressProof> findByExpiryDate(LocalDate expiryDate);
    List<AddressProof> findByRegion(String region);
    List<AddressProof> findByStatus(String status);
    List<AddressProof> findByExternalId(String externalId);
    List<AddressProof> findByBranchCode(String branchCode);
    List<AddressProof> findByAccountId(String accountId);
    List<AddressProof> findByRiskBand(String riskBand);
    List<AddressProof> findByDueDate(LocalDate dueDate);
    List<AddressProof> findByNote(String note);
    List<AddressProof> findByChannel(String channel);
    List<AddressProof> findByReference(String reference);
}
