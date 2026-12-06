package com.brackenholt.onboarding.events2.repository;

import com.brackenholt.onboarding.events2.domain.AddressProof;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AddressProofRepository {

    Optional<AddressProof> findById(String id);

    AddressProof save(AddressProof value);

    List<AddressProof> findByCustomerId(String customerId);
    List<AddressProof> findByAccountId(String accountId);
    List<AddressProof> findByExpiryDate(LocalDate expiryDate);
    List<AddressProof> findByExternalId(String externalId);
    List<AddressProof> findByStatus(String status);
    List<AddressProof> findByReasonCode(String reasonCode);
    List<AddressProof> findByApprovedBy(String approvedBy);
    List<AddressProof> findByReference(String reference);
    List<AddressProof> findByEffectiveDate(LocalDate effectiveDate);
    List<AddressProof> findByProductCode(String productCode);
}
