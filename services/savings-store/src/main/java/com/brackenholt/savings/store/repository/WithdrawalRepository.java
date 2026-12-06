package com.brackenholt.savings.store.repository;

import com.brackenholt.savings.store.domain.Withdrawal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WithdrawalRepository {

    Optional<Withdrawal> findById(String id);

    Withdrawal save(Withdrawal value);

    List<Withdrawal> findByCurrency(String currency);
    List<Withdrawal> findByBranchCode(String branchCode);
    List<Withdrawal> findByNote(String note);
    List<Withdrawal> findByReasonCode(String reasonCode);
    List<Withdrawal> findByStatus(String status);
    List<Withdrawal> findByReference(String reference);
    List<Withdrawal> findByAccountId(String accountId);
    List<Withdrawal> findByCustomerId(String customerId);
    List<Withdrawal> findByEffectiveDate(LocalDate effectiveDate);
    List<Withdrawal> findByChannel(String channel);
    List<Withdrawal> findByDueDate(LocalDate dueDate);
}
