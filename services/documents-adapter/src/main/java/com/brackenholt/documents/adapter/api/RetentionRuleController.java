package com.brackenholt.documents.adapter.api;

import com.brackenholt.documents.adapter.domain.RetentionRule;
import com.brackenholt.documents.adapter.service.RetentionRuleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/retention-rules")
public class RetentionRuleController {

    private final RetentionRuleService service;

    public RetentionRuleController(RetentionRuleService service) {
        this.service = service;
    }

    @PostMapping
    public RetentionRule create(@RequestBody RetentionRule retentionRule) {
        return service.create(retentionRule);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<RetentionRule> byApprovedBy(@RequestParam String approvedBy) {
        // search retention-rules by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<RetentionRule> byReasonCode(@RequestParam String reasonCode) {
        // search retention-rules by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<RetentionRule> byExternalId(@RequestParam String externalId) {
        // search retention-rules by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
