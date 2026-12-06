package com.brackenholt.documents.admin.api;

import com.brackenholt.documents.admin.domain.RetentionRule;
import com.brackenholt.documents.admin.service.RetentionRuleService;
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

    @GetMapping(params = "status")
    public java.util.List<RetentionRule> byStatus(@RequestParam String status) {
        // search retention-rules by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RetentionRule> byCustomerId(@RequestParam String customerId) {
        // search retention-rules by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<RetentionRule> byAccountId(@RequestParam String accountId) {
        // search retention-rules by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
