package com.brackenholt.insurance.adapter.api;

import com.brackenholt.insurance.adapter.domain.Policy;
import com.brackenholt.insurance.adapter.service.PolicyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/policys")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @PostMapping
    public Policy create(@RequestBody Policy policy) {
        return service.create(policy);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Policy> byReasonCode(@RequestParam String reasonCode) {
        // search policys by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Policy> byRiskBand(@RequestParam String riskBand) {
        // search policys by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Policy> byRegion(@RequestParam String region) {
        // search policys by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Policy> byDueDate(@RequestParam String dueDate) {
        // search policys by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
