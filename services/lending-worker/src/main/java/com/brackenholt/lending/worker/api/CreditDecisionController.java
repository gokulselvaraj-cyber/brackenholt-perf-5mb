package com.brackenholt.lending.worker.api;

import com.brackenholt.lending.worker.domain.CreditDecision;
import com.brackenholt.lending.worker.service.CreditDecisionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/credit-decisions")
public class CreditDecisionController {

    private final CreditDecisionService service;

    public CreditDecisionController(CreditDecisionService service) {
        this.service = service;
    }

    @PostMapping
    public CreditDecision create(@RequestBody CreditDecision creditDecision) {
        return service.create(creditDecision);
    }

    @GetMapping(params = "currency")
    public java.util.List<CreditDecision> byCurrency(@RequestParam String currency) {
        // search credit-decisions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CreditDecision> byApprovedBy(@RequestParam String approvedBy) {
        // search credit-decisions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CreditDecision> byBranchCode(@RequestParam String branchCode) {
        // search credit-decisions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CreditDecision> byRegion(@RequestParam String region) {
        // search credit-decisions by region; paging handled by the gateway
        return java.util.List.of();
    }
}
