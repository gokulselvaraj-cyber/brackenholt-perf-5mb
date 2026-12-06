package com.brackenholt.fraud.ops2.repository;

import com.brackenholt.fraud.ops2.domain.Rule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RuleRepository {

    Optional<Rule> findById(String id);

    Rule save(Rule value);

    List<Rule> findByReasonCode(String reasonCode);
    List<Rule> findByProductCode(String productCode);
    List<Rule> findByCurrency(String currency);
    List<Rule> findByChannel(String channel);
    List<Rule> findByStatus(String status);
    List<Rule> findByCustomerId(String customerId);
    List<Rule> findByNote(String note);
    List<Rule> findByRegion(String region);
    List<Rule> findByExternalId(String externalId);
    List<Rule> findByRiskBand(String riskBand);
    List<Rule> findByDueDate(LocalDate dueDate);
    List<Rule> findByEffectiveDate(LocalDate effectiveDate);
}
