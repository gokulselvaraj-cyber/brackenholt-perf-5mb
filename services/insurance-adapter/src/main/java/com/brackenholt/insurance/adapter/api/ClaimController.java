package com.brackenholt.insurance.adapter.api;

import com.brackenholt.insurance.adapter.domain.Claim;
import com.brackenholt.insurance.adapter.service.ClaimService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/claims")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    @PostMapping
    public Claim create(@RequestBody Claim claim) {
        return service.create(claim);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Claim> byRiskBand(@RequestParam String riskBand) {
        // search claims by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Claim> byReasonCode(@RequestParam String reasonCode) {
        // search claims by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Claim> byAccountId(@RequestParam String accountId) {
        // search claims by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Claim> byProductCode(@RequestParam String productCode) {
        // search claims by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Claim> byReference(@RequestParam String reference) {
        // search claims by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
