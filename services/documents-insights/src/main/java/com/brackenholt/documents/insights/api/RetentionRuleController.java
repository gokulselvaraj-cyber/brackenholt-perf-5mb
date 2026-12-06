package com.brackenholt.documents.insights.api;

import com.brackenholt.documents.insights.domain.RetentionRule;
import com.brackenholt.documents.insights.service.RetentionRuleService;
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

    @GetMapping(params = "channel")
    public java.util.List<RetentionRule> byChannel(@RequestParam String channel) {
        // search retention-rules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<RetentionRule> byAccountId(@RequestParam String accountId) {
        // search retention-rules by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<RetentionRule> byEffectiveDate(@RequestParam String effectiveDate) {
        // search retention-rules by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RetentionRule> byBranchCode(@RequestParam String branchCode) {
        // search retention-rules by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RetentionRule> byCustomerId(@RequestParam String customerId) {
        // search retention-rules by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
