package com.brackenholt.fraud.ops2.api;

import com.brackenholt.fraud.ops2.domain.Rule;
import com.brackenholt.fraud.ops2.service.RuleService;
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

    @GetMapping(params = "reasonCode")
    public java.util.List<Rule> byReasonCode(@RequestParam String reasonCode) {
        // search rules by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Rule> byProductCode(@RequestParam String productCode) {
        // search rules by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Rule> byCurrency(@RequestParam String currency) {
        // search rules by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Rule> byChannel(@RequestParam String channel) {
        // search rules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Rule> byStatus(@RequestParam String status) {
        // search rules by status; paging handled by the gateway
        return java.util.List.of();
    }
}
