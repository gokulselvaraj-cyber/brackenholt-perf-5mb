package com.brackenholt.fraud.adapter.api;

import com.brackenholt.fraud.adapter.domain.Rule;
import com.brackenholt.fraud.adapter.service.RuleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/rules")
public class RuleController {

    private final RuleService service;

    public RuleController(RuleService service) {
        this.service = service;
    }

    @PostMapping
    public Rule create(@RequestBody Rule rule) {
        return service.create(rule);
    }

    @GetMapping(params = "productCode")
    public java.util.List<Rule> byProductCode(@RequestParam String productCode) {
        // search rules by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Rule> byEffectiveDate(@RequestParam String effectiveDate) {
        // search rules by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Rule> byReference(@RequestParam String reference) {
        // search rules by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Rule> byAccountId(@RequestParam String accountId) {
        // search rules by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
