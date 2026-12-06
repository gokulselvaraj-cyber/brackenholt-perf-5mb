package com.brackenholt.documents.admin.repository;

import com.brackenholt.documents.admin.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByRegion(String region);
    List<Template> findByNote(String note);
    List<Template> findByChannel(String channel);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByAccountId(String accountId);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByProductCode(String productCode);
    List<Template> findByExternalId(String externalId);
    List<Template> findByCurrency(String currency);
}
