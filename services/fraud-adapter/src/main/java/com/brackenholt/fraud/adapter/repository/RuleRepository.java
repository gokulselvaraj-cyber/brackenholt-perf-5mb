package com.brackenholt.fraud.adapter.repository;

import com.brackenholt.fraud.adapter.domain.Rule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RuleRepository {

    Optional<Rule> findById(String id);

    Rule save(Rule value);

    List<Rule> findByProductCode(String productCode);
    List<Rule> findByEffectiveDate(LocalDate effectiveDate);
    List<Rule> findByReference(String reference);
    List<Rule> findByAccountId(String accountId);
    List<Rule> findByExternalId(String externalId);
    List<Rule> findByApprovedBy(String approvedBy);
    List<Rule> findByChannel(String channel);
    List<Rule> findByStatus(String status);
    List<Rule> findByCurrency(String currency);
    List<Rule> findByDueDate(LocalDate dueDate);
}
