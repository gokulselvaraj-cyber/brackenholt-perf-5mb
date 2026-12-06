package com.brackenholt.disputes.rules.repository;

import com.brackenholt.disputes.rules.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByNote(String note);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByStatus(String status);
}
