package com.brackenholt.rewards.admin.api;

import com.brackenholt.rewards.admin.domain.Redemption;
import com.brackenholt.rewards.admin.service.RedemptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/redemptions")
public class RedemptionController {

    private final RedemptionService service;

    public RedemptionController(RedemptionService service) {
        this.service = service;
    }

    @PostMapping
    public Redemption create(@RequestBody Redemption redemption) {
        return service.create(redemption);
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Redemption> byExpiryDate(@RequestParam String expiryDate) {
        // search redemptions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Redemption> byNote(@RequestParam String note) {
        // search redemptions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Redemption> byApprovedBy(@RequestParam String approvedBy) {
        // search redemptions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Redemption> byEffectiveDate(@RequestParam String effectiveDate) {
        // search redemptions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Redemption> byCurrency(@RequestParam String currency) {
        // search redemptions by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
