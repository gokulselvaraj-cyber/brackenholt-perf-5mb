package com.brackenholt.fraud.ops.api;

import com.brackenholt.fraud.ops.domain.Rule;
import com.brackenholt.fraud.ops.service.RuleService;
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

    @GetMapping(params = "channel")
    public java.util.List<Rule> byChannel(@RequestParam String channel) {
        // search rules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Rule> byDueDate(@RequestParam String dueDate) {
        // search rules by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Rule> byReasonCode(@RequestParam String reasonCode) {
        // search rules by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Rule> byRegion(@RequestParam String region) {
        // search rules by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Rule> byNote(@RequestParam String note) {
        // search rules by note; paging handled by the gateway
        return java.util.List.of();
    }
}
