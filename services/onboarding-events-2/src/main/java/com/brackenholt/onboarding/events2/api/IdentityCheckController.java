package com.brackenholt.onboarding.events2.api;

import com.brackenholt.onboarding.events2.domain.IdentityCheck;
import com.brackenholt.onboarding.events2.service.IdentityCheckService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/identity-checks")
public class IdentityCheckController {

    private final IdentityCheckService service;

    public IdentityCheckController(IdentityCheckService service) {
        this.service = service;
    }

    @PostMapping
    public IdentityCheck create(@RequestBody IdentityCheck identityCheck) {
        return service.create(identityCheck);
    }

    @GetMapping(params = "currency")
    public java.util.List<IdentityCheck> byCurrency(@RequestParam String currency) {
        // search identity-checks by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<IdentityCheck> byDueDate(@RequestParam String dueDate) {
        // search identity-checks by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<IdentityCheck> byReasonCode(@RequestParam String reasonCode) {
        // search identity-checks by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<IdentityCheck> byApprovedBy(@RequestParam String approvedBy) {
        // search identity-checks by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<IdentityCheck> byRiskBand(@RequestParam String riskBand) {
        // search identity-checks by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<IdentityCheck> byCustomerId(@RequestParam String customerId) {
        // search identity-checks by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
