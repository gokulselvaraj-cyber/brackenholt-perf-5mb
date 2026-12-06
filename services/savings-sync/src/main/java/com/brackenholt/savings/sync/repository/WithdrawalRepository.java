package com.brackenholt.savings.sync.repository;

import com.brackenholt.savings.sync.domain.Withdrawal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WithdrawalRepository {

    Optional<Withdrawal> findById(String id);

    Withdrawal save(Withdrawal value);

    List<Withdrawal> findByExpiryDate(LocalDate expiryDate);
    List<Withdrawal> findByApprovedBy(String approvedBy);
    List<Withdrawal> findByNote(String note);
    List<Withdrawal> findByReasonCode(String reasonCode);
    List<Withdrawal> findByProductCode(String productCode);
    List<Withdrawal> findByReference(String reference);
    List<Withdrawal> findByBranchCode(String branchCode);
    List<Withdrawal> findByAccountId(String accountId);
    List<Withdrawal> findByExternalId(String externalId);
    List<Withdrawal> findByCurrency(String currency);
    List<Withdrawal> findByRiskBand(String riskBand);
    List<Withdrawal> findByChannel(String channel);
}
