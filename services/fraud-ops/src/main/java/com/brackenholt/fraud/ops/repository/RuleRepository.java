package com.brackenholt.fraud.ops.repository;

import com.brackenholt.fraud.ops.domain.Rule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RuleRepository {

    Optional<Rule> findById(String id);

    Rule save(Rule value);

    List<Rule> findByChannel(String channel);
    List<Rule> findByDueDate(LocalDate dueDate);
    List<Rule> findByReasonCode(String reasonCode);
    List<Rule> findByRegion(String region);
    List<Rule> findByNote(String note);
    List<Rule> findByProductCode(String productCode);
    List<Rule> findByExpiryDate(LocalDate expiryDate);
    List<Rule> findByReference(String reference);
    List<Rule> findByExternalId(String externalId);
    List<Rule> findByCustomerId(String customerId);
    List<Rule> findByCurrency(String currency);
    List<Rule> findByStatus(String status);
    List<Rule> findByBranchCode(String branchCode);
}
