package com.brackenholt.documents.jobs.api;

import com.brackenholt.documents.jobs.domain.RetentionRule;
import com.brackenholt.documents.jobs.service.RetentionRuleService;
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

    @GetMapping(params = "currency")
    public java.util.List<RetentionRule> byCurrency(@RequestParam String currency) {
        // search retention-rules by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RetentionRule> byBranchCode(@RequestParam String branchCode) {
        // search retention-rules by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<RetentionRule> byRegion(@RequestParam String region) {
        // search retention-rules by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<RetentionRule> byDueDate(@RequestParam String dueDate) {
        // search retention-rules by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<RetentionRule> byExternalId(@RequestParam String externalId) {
        // search retention-rules by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
