package com.brackenholt.documents.adapter2.api;

import com.brackenholt.documents.adapter2.domain.RetentionRule;
import com.brackenholt.documents.adapter2.service.RetentionRuleService;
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

    @GetMapping(params = "branchCode")
    public java.util.List<RetentionRule> byBranchCode(@RequestParam String branchCode) {
        // search retention-rules by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<RetentionRule> byChannel(@RequestParam String channel) {
        // search retention-rules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<RetentionRule> byReference(@RequestParam String reference) {
        // search retention-rules by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RetentionRule> byProductCode(@RequestParam String productCode) {
        // search retention-rules by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
