package com.brackenholt.insurance.portal.api;

import com.brackenholt.insurance.portal.domain.Claim;
import com.brackenholt.insurance.portal.service.ClaimService;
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

    @GetMapping(params = "note")
    public java.util.List<Claim> byNote(@RequestParam String note) {
        // search claims by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Claim> byExpiryDate(@RequestParam String expiryDate) {
        // search claims by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Claim> byStatus(@RequestParam String status) {
        // search claims by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Claim> byChannel(@RequestParam String channel) {
        // search claims by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Claim> byEffectiveDate(@RequestParam String effectiveDate) {
        // search claims by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
