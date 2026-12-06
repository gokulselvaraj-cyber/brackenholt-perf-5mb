package com.brackenholt.documents.adapter.repository;

import com.brackenholt.documents.adapter.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByChannel(String channel);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByRegion(String region);
    List<Template> findByExternalId(String externalId);
    List<Template> findByCurrency(String currency);
    List<Template> findByAccountId(String accountId);
    List<Template> findByStatus(String status);
    List<Template> findByReference(String reference);
}
