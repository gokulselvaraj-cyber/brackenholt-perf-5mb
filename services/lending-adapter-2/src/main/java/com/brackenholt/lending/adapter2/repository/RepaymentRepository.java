package com.brackenholt.lending.adapter2.repository;

import com.brackenholt.lending.adapter2.domain.Repayment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RepaymentRepository {

    Optional<Repayment> findById(String id);

    Repayment save(Repayment value);

    List<Repayment> findByApprovedBy(String approvedBy);
    List<Repayment> findByProductCode(String productCode);
    List<Repayment> findByChannel(String channel);
    List<Repayment> findByRiskBand(String riskBand);
    List<Repayment> findByNote(String note);
    List<Repayment> findByStatus(String status);
    List<Repayment> findByCurrency(String currency);
    List<Repayment> findByAccountId(String accountId);
    List<Repayment> findByCustomerId(String customerId);
    List<Repayment> findByBranchCode(String branchCode);
    List<Repayment> findByEffectiveDate(LocalDate effectiveDate);
    List<Repayment> findByDueDate(LocalDate dueDate);
    List<Repayment> findByReference(String reference);
}
