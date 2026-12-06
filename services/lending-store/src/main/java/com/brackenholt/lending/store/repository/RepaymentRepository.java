package com.brackenholt.lending.store.repository;

import com.brackenholt.lending.store.domain.Repayment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RepaymentRepository {

    Optional<Repayment> findById(String id);

    Repayment save(Repayment value);

    List<Repayment> findByNote(String note);
    List<Repayment> findByReasonCode(String reasonCode);
    List<Repayment> findByAccountId(String accountId);
    List<Repayment> findByStatus(String status);
    List<Repayment> findByDueDate(LocalDate dueDate);
    List<Repayment> findByApprovedBy(String approvedBy);
    List<Repayment> findByChannel(String channel);
    List<Repayment> findByRegion(String region);
    List<Repayment> findByProductCode(String productCode);
    List<Repayment> findByCustomerId(String customerId);
    List<Repayment> findByExternalId(String externalId);
}
